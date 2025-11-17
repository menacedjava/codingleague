package uz.pdp.codingleague1.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionResultRequest {

    @NotNull(message = "Competition ID is required")
    private Long competitionId;

    @NotNull(message = "Team ID is required")
    private Long teamId;

    @NotNull(message = "Rank is required")
    private Integer rank;

    @NotNull(message = "Points earned is required")
    private Integer pointsEarned;

    private String notes;
}
