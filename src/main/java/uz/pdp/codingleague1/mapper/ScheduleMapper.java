package uz.pdp.codingleague1.mapper;
import org.mapstruct.*;
import uz.pdp.codingleague1.dto.request.ScheduleRequest;
import uz.pdp.codingleague1.dto.response.ScheduleResponse;
import uz.pdp.codingleague1.model.Schedule;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ScheduleMapper {

    @Mapping(target = "status", expression = "java(schedule.getStatus().name())")
    ScheduleResponse toResponse(Schedule schedule);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Schedule toEntity(ScheduleRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(ScheduleRequest request, @MappingTarget Schedule schedule);

    List<ScheduleResponse> toResponseList(List<Schedule> schedules);
}
