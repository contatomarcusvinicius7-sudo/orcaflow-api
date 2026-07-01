package br.com.orcaflow.api.controller;

import br.com.orcaflow.api.dto.FollowUpResponse;
import br.com.orcaflow.api.service.FollowUpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping({"/api/followups", "/api/follow-ups"})
public class FollowUpController {
    private final FollowUpService followUpService;

    public FollowUpController(FollowUpService followUpService) {
        this.followUpService = followUpService;
    }

    @GetMapping
    public ResponseEntity<List<FollowUpResponse>> list() {
        return ResponseEntity.ok(followUpService.list());
    }

    @PatchMapping("/{id}/done")
    public ResponseEntity<FollowUpResponse> markDone(@PathVariable UUID id) {
        return ResponseEntity.ok(followUpService.markDone(id));
    }
}
