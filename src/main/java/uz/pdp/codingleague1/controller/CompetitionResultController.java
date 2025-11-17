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
import uz.pdp.codingleague1.dto.request.CompetitionResultRequest;
import uz.pdp.codingleague1.dto.response.CompetitionResultResponse;
import uz.pdp.codingleague1.service.CompetitionResultService;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
@Tag(name = "Competition Results", description = "Competition result management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class CompetitionResultController {

    private final CompetitionResultService resultService;

    @GetMapping
    @Operation(summary = "Get all competition results")
    public ResponseEntity<List<CompetitionResultResponse>> getAllResults() {
        return ResponseEntity.ok(resultService.getAllResults());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get competition result by ID")
    public ResponseEntity<CompetitionResultResponse> getResultById(@PathVariable Long id) {
        return ResponseEntity.ok(resultService.getResultById(id));
    }

    @GetMapping("/competition/{competitionId}")
    @Operation(summary = "Get all results for a specific competition")
    public ResponseEntity<List<CompetitionResultResponse>> getResultsByCompetition(
            @PathVariable Long competitionId) {
        return ResponseEntity.ok(resultService.getResultsByCompetition(competitionId));
    }

    @GetMapping("/team/{teamId}")
    @Operation(summary = "Get all results for a specific team")
    public ResponseEntity<List<CompetitionResultResponse>> getResultsByTeam(
            @PathVariable Long teamId) {
        return ResponseEntity.ok(resultService.getResultsByTeam(teamId));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new competition result (Admin only)")
    public ResponseEntity<CompetitionResultResponse> createResult(
            @Valid @RequestBody CompetitionResultRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(resultService.createResult(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update a competition result (Admin only)")
    public ResponseEntity<CompetitionResultResponse> updateResult(
            @PathVariable Long id,
            @Valid @RequestBody CompetitionResultRequest request) {
        return ResponseEntity.ok(resultService.updateResult(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a competition result (Admin only)")
    public ResponseEntity<Void> deleteResult(@PathVariable Long id) {
        resultService.deleteResult(id);
        return ResponseEntity.noContent().build();
    }
}
