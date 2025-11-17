package uz.pdp.codingleague1.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamRequest {

    @NotBlank(message = "Team name is required")
    private String name;

    @NotNull(message = "Points is required")
    private Integer points;

    @NotNull(message = "Wins is required")
    private Integer wins;

    @NotNull(message = "Competitions is required")
    private Integer competitions;

    private Integer rankChange;

    private String description;

    private List<String> members = new ArrayList<>();
}
