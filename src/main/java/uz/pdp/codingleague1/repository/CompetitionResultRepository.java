package uz.pdp.codingleague1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.pdp.codingleague1.model.CompetitionResult;

import java.util.List;

@Repository
public interface CompetitionResultRepository extends JpaRepository<CompetitionResult, Long> {
    List<CompetitionResult> findByCompetitionId(Long competitionId);
    List<CompetitionResult> findByTeamId(Long teamId);
}
