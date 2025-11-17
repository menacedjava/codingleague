package uz.pdp.codingleague1.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.codingleague1.dto.request.CompetitionResultRequest;
import uz.pdp.codingleague1.dto.response.CompetitionResultResponse;
import uz.pdp.codingleague1.model.Competition;
import uz.pdp.codingleague1.model.CompetitionResult;
import uz.pdp.codingleague1.model.Team;
import uz.pdp.codingleague1.exeption.ResourceNotFoundException;
import uz.pdp.codingleague1.mapper.CompetitionResultMapper;
import uz.pdp.codingleague1.repository.CompetitionRepository;
import uz.pdp.codingleague1.repository.CompetitionResultRepository;
import uz.pdp.codingleague1.repository.TeamRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompetitionResultService {

    private final CompetitionResultRepository resultRepository;
    private final CompetitionRepository competitionRepository;
    private final TeamRepository teamRepository;
    private final CompetitionResultMapper resultMapper;
    private final TeamService teamService;

    @Transactional(readOnly = true)
    public List<CompetitionResultResponse> getAllResults() {
        return resultRepository.findAll().stream()
                .map(resultMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CompetitionResultResponse getResultById(Long id) {
        CompetitionResult result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competition result not found: " + id));
        return resultMapper.toResponse(result);
    }

    @Transactional(readOnly = true)
    public List<CompetitionResultResponse> getResultsByCompetition(Long competitionId) {
        return resultRepository.findByCompetitionId(competitionId).stream()
                .map(resultMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CompetitionResultResponse> getResultsByTeam(Long teamId) {
        return resultRepository.findByTeamId(teamId).stream()
                .map(resultMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public CompetitionResultResponse createResult(CompetitionResultRequest request) {
        Competition competition = competitionRepository.findById(request.getCompetitionId())
                .orElseThrow(() -> new ResourceNotFoundException("Competition not found: " + request.getCompetitionId()));

        Team team = teamRepository.findById(request.getTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + request.getTeamId()));

        CompetitionResult result = CompetitionResult.builder()
                .competition(competition)
                .team(team)
                .rank(request.getRank())
                .pointsEarned(request.getPointsEarned())
                .notes(request.getNotes())
                .build();

        result = resultRepository.save(result);

        // Update team points and statistics
        boolean won = request.getRank() == 1;
        teamService.updateTeamPoints(team.getName(), request.getPointsEarned(), won);

        return resultMapper.toResponse(result);
    }

    @Transactional
    public CompetitionResultResponse updateResult(Long id, CompetitionResultRequest request) {
        CompetitionResult result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competition result not found: " + id));

        // Calculate point difference for team update
        Integer oldPoints = result.getPointsEarned();
        Integer newPoints = request.getPointsEarned();
        Integer pointDifference = newPoints - oldPoints;

        Competition competition = competitionRepository.findById(request.getCompetitionId())
                .orElseThrow(() -> new ResourceNotFoundException("Competition not found: " + request.getCompetitionId()));

        Team team = teamRepository.findById(request.getTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + request.getTeamId()));

        result.setCompetition(competition);
        result.setTeam(team);
        result.setRank(request.getRank());
        result.setPointsEarned(request.getPointsEarned());
        result.setNotes(request.getNotes());

        result = resultRepository.save(result);

        // Update team points if points changed
        if (pointDifference != 0) {
            teamService.updateTeamPoints(team.getName(), pointDifference, false);
        }

        return resultMapper.toResponse(result);
    }

    @Transactional
    public void deleteResult(Long id) {
        CompetitionResult result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competition result not found: " + id));

        // Subtract points from team before deleting
        Team team = result.getTeam();
        team.setPoints(team.getPoints() - result.getPointsEarned());
        team.setCompetitions(team.getCompetitions() - 1);
        if (result.getRank() == 1) {
            team.setWins(team.getWins() - 1);
        }
        teamRepository.save(team);

        resultRepository.delete(result);
    }
}
