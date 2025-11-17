package uz.pdp.codingleague1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.codingleague1.dto.request.CompetitionRequest;
import uz.pdp.codingleague1.dto.response.CompetitionResponse;
import uz.pdp.codingleague1.exeption.ResourceNotFoundException;
import uz.pdp.codingleague1.mapper.CompetitionMapper;
import uz.pdp.codingleague1.model.Competition;
import uz.pdp.codingleague1.repository.CompetitionRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompetitionService {

    private final CompetitionRepository competitionRepository;
    private final CompetitionMapper competitionMapper;

    @Transactional(readOnly = true)
    public List<CompetitionResponse> getAllCompetitions() {
        return competitionRepository.findAllByOrderByDateDesc().stream()
                .map(competitionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CompetitionResponse getCompetitionById(Long id) {
        Competition competition = competitionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competition not found: " + id));
        return competitionMapper.toResponse(competition);
    }

    @Transactional(readOnly = true)
    public List<CompetitionResponse> getCompetitionsByStatus(Competition.Status status) {
        return competitionRepository.findByStatus(status).stream()
                .map(competitionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public CompetitionResponse createCompetition(CompetitionRequest request) {
        Competition competition = competitionMapper.toEntity(request);
        competition = competitionRepository.save(competition);
        return competitionMapper.toResponse(competition);
    }

    @Transactional
    public CompetitionResponse updateCompetition(Long id, CompetitionRequest request) {
        Competition competition = competitionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competition not found: " + id));

        competitionMapper.updateEntity(request, competition);
        competition = competitionRepository.save(competition);
        return competitionMapper.toResponse(competition);
    }

    @Transactional
    public void deleteCompetition(Long id) {
        Competition competition = competitionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competition not found: " + id));
        competitionRepository.delete(competition);
    }
}
