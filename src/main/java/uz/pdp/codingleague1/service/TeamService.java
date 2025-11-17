package uz.pdp.codingleague1.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.codingleague1.dto.request.TeamRequest;
import uz.pdp.codingleague1.dto.response.TeamResponse;
import uz.pdp.codingleague1.model.Team;
import uz.pdp.codingleague1.exeption.ResourceAlreadyExistsException;
import uz.pdp.codingleague1.exeption.ResourceNotFoundException;
import uz.pdp.codingleague1.mapper.TeamMapper;
import uz.pdp.codingleague1.repository.TeamRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeams() {
        return teamRepository.findAllOrderedByRank().stream()
                .map(teamMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TeamResponse getTeamByName(String name) {
        Team team = teamRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + name));
        return teamMapper.toResponse(team);
    }

    @Transactional
    public TeamResponse createTeam(TeamRequest request) {
        if (teamRepository.existsByName(request.getName())) {
            throw new ResourceAlreadyExistsException("Team already exists: " + request.getName());
        }

        Team team = teamMapper.toEntity(request);
        team = teamRepository.save(team);
        return teamMapper.toResponse(team);
    }

    @Transactional
    public TeamResponse updateTeam(String name, TeamRequest request) {
        Team team = teamRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + name));

        if (!name.equals(request.getName()) && teamRepository.existsByName(request.getName())) {
            throw new ResourceAlreadyExistsException("Team name already exists: " + request.getName());
        }

        teamMapper.updateEntity(request, team);
        team = teamRepository.save(team);
        return teamMapper.toResponse(team);
    }

    @Transactional
    public void deleteTeam(String name) {
        Team team = teamRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + name));
        teamRepository.delete(team);
    }

    @Transactional
    public void updateTeamPoints(String name, Integer points, Boolean won) {
        Team team = teamRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + name));

        team.setPoints(team.getPoints() + points);
        team.setCompetitions(team.getCompetitions() + 1);
        if (won) {
            team.setWins(team.getWins() + 1);
        }

        teamRepository.save(team);
    }
}
