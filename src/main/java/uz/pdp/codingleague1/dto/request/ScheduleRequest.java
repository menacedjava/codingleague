package uz.pdp.codingleague1.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.codingleague1.model.Schedule;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleRequest {

    @NotBlank(message = "Event name is required")
    private String name;

    @NotNull(message = "Date is required")
    private LocalDateTime date;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Status is required")
    private Schedule.Status status;

    private String description;

    private List<String> participants = new ArrayList<>();
}
