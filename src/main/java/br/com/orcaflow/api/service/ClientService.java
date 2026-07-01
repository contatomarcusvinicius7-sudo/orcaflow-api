package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.ClientRequest;
import br.com.orcaflow.api.dto.ClientResponse;
import br.com.orcaflow.api.entity.Client;
import br.com.orcaflow.api.enums.ClientStatus;
import br.com.orcaflow.api.exception.NotFoundException;
import br.com.orcaflow.api.repository.CompanyRepository;
import br.com.orcaflow.api.repository.ClientRepository;
import br.com.orcaflow.api.security.CurrentUserProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ClientService {
    private final ClientRepository clientRepository;
    private final CompanyRepository companyRepository;
    private final CurrentUserProvider currentUserProvider;
    private final MapperService mapper;

    public ClientService(ClientRepository clientRepository, CompanyRepository companyRepository, CurrentUserProvider currentUserProvider, MapperService mapper) {
        this.clientRepository = clientRepository;
        this.companyRepository = companyRepository;
        this.currentUserProvider = currentUserProvider;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> list() {
        UUID companyId = currentUserProvider.get().companyId();
        return clientRepository.findByCompanyIdOrderByCreatedAtDesc(companyId).stream()
                .map(mapper::toClientResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClientResponse get(UUID id) {
        UUID companyId = currentUserProvider.get().companyId();
        Client client = getEntity(id, companyId);
        return mapper.toClientResponse(client);
    }

    @Transactional
    public ClientResponse create(ClientRequest request) {
        UUID companyId = currentUserProvider.get().companyId();
        var company = companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Empresa não encontrada."));

        Client client = new Client();
        client.setCompany(company);
        client.setName(request.name().trim());
        client.setWhatsapp(normalizePhone(request.whatsapp()));
        client.setCity(request.city().trim());
        client.setEnvironment(request.environment().trim());
        client.setStatus(ClientStatus.fromApiValue(request.status()));
        client.setLastContact(LocalDateTime.now());
        client.setObservations(blankToNull(request.observations()));

        return mapper.toClientResponse(clientRepository.save(client));
    }

    public Client getEntity(UUID id, UUID companyId) {
        return clientRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado."));
    }

    private String normalizePhone(String phone) {
        return phone == null ? "" : phone.replaceAll("\\D", "");
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
