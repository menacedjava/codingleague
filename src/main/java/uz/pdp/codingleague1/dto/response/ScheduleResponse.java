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
public class ScheduleResponse {
    private Long id;
    private String name;
    private LocalDateTime date;
    private String location;
    private String status;
    private String description;
    private List<String> participants;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
