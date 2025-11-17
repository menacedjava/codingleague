package uz.pdp.codingleague1.mapper;

import org.mapstruct.*;
import uz.pdp.codingleague1.dto.request.TeamRequest;
import uz.pdp.codingleague1.dto.response.TeamResponse;
import uz.pdp.codingleague1.model.Team;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TeamMapper {

    @Mapping(target = "rank", expression = "java(0)")
    @Mapping(target = "change", source = "rankChange")
    TeamResponse toResponse(Team team);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "rankChange", source = "rankChange")
    Team toEntity(TeamRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "rankChange", source = "rankChange")
    void updateEntity(TeamRequest request, @MappingTarget Team team);

    List<TeamResponse> toResponseList(List<Team> teams);
}
