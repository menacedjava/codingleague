package uz.pdp.codingleague1.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionResponse {
    private Long id;
    private String name;
    private String location;
    private LocalDateTime date;
    private Integer points;
    private String status;
    private String description;
    private List<String> teams;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
