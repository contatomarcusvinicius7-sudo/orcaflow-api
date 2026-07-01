package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.FollowUpResponse;
import br.com.orcaflow.api.entity.FollowUp;
import br.com.orcaflow.api.enums.FollowUpStatus;
import br.com.orcaflow.api.exception.NotFoundException;
import br.com.orcaflow.api.repository.FollowUpRepository;
import br.com.orcaflow.api.security.CurrentUserProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class FollowUpService {
    private final FollowUpRepository followUpRepository;
    private final CurrentUserProvider currentUserProvider;
    private final MapperService mapper;

    public FollowUpService(FollowUpRepository followUpRepository, CurrentUserProvider currentUserProvider, MapperService mapper) {
        this.followUpRepository = followUpRepository;
        this.currentUserProvider = currentUserProvider;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<FollowUpResponse> list() {
        UUID companyId = currentUserProvider.get().companyId();
        return followUpRepository.findByCompanyIdOrderByScheduledAtAsc(companyId).stream()
                .map(this::updateStatusIfLate)
                .map(mapper::toFollowUpResponse)
                .toList();
    }

    @Transactional
    public FollowUpResponse markDone(UUID id) {
        UUID companyId = currentUserProvider.get().companyId();
        FollowUp followUp = followUpRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new NotFoundException("Follow-up não encontrado."));

        followUp.setStatus(FollowUpStatus.FEITO);
        followUp.setDoneAt(LocalDateTime.now());
        return mapper.toFollowUpResponse(followUpRepository.save(followUp));
    }

    private FollowUp updateStatusIfLate(FollowUp followUp) {
        if (followUp.getStatus() == FollowUpStatus.PENDENTE && followUp.getScheduledAt().isBefore(LocalDateTime.now())) {
            followUp.setStatus(FollowUpStatus.ATRASADO);
        }
        return followUp;
    }
}
