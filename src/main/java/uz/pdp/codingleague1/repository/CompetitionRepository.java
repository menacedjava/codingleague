package uz.pdp.codingleague1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.pdp.codingleague1.model.Competition;

import java.util.List;

@Repository
public interface CompetitionRepository extends JpaRepository<Competition, Long> {
    List<Competition> findByStatus(Competition.Status status);
    List<Competition> findAllByOrderByDateDesc();
}
