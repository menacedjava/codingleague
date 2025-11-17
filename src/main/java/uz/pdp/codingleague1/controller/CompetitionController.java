package uz.pdp.codingleague1.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.codingleague1.dto.request.CompetitionRequest;
import uz.pdp.codingleague1.dto.response.CompetitionResponse;
import uz.pdp.codingleague1.model.Competition;
import uz.pdp.codingleague1.service.CompetitionService;

import java.util.List;

@RestController
@RequestMapping("/api/competitions")
@RequiredArgsConstructor
@Tag(name = "Competitions", description = "Competition management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class CompetitionController {

    private final CompetitionService competitionService;

    @GetMapping
    @Operation(summary = "Get all competitions")
    public ResponseEntity<List<CompetitionResponse>> getAllCompetitions() {
        return ResponseEntity.ok(competitionService.getAllCompetitions());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get competition by ID")
    public ResponseEntity<CompetitionResponse> getCompetitionById(@PathVariable Long id) {
        return ResponseEntity.ok(competitionService.getCompetitionById(id));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get competitions by status")
    public ResponseEntity<List<CompetitionResponse>> getCompetitionsByStatus(
            @PathVariable Competition.Status status) {
        return ResponseEntity.ok(competitionService.getCompetitionsByStatus(status));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new competition (Admin only)")
    public ResponseEntity<CompetitionResponse> createCompetition(
            @Valid @RequestBody CompetitionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(competitionService.createCompetition(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update a competition (Admin only)")
    public ResponseEntity<CompetitionResponse> updateCompetition(
            @PathVariable Long id,
            @Valid @RequestBody CompetitionRequest request) {
        return ResponseEntity.ok(competitionService.updateCompetition(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a competition (Admin only)")
    public ResponseEntity<Void> deleteCompetition(@PathVariable Long id) {
        competitionService.deleteCompetition(id);
        return ResponseEntity.noContent().build();
    }
}
