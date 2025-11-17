package uz.pdp.codingleague1.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionResultResponse {
    private Long id;
    private Long competitionId;
    private String competitionName;
    private Long teamId;
    private String teamName;
    private Integer rank;
    private Integer pointsEarned;
    private String notes;
}
