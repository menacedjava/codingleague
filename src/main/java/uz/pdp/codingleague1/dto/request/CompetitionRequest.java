package uz.pdp.codingleague1.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.codingleague1.model.Competition;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionRequest {

    @NotBlank(message = "Competition name is required")
    private String name;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Date is required")
    private LocalDateTime date;

    @NotNull(message = "Points is required")
    private Integer points;

    @NotNull(message = "Status is required")
    private Competition.Status status;

    private String description;

    private List<String> teams = new ArrayList<>();
}
