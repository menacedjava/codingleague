package uz.pdp.codingleague1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uz.pdp.codingleague1.model.Team;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByName(String name);
    Boolean existsByName(String name);

    @Query("SELECT t FROM Team t ORDER BY t.points DESC, t.wins DESC")
    List<Team> findAllOrderedByRank();
}
