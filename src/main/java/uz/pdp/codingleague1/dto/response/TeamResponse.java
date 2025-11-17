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
public class TeamResponse {
    private Long id;
    private Integer rank;
    private String name;
    private Integer points;
    private Integer wins;
    private Integer competitions;
    private Integer change;
    private String description;
    private List<String> members;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
