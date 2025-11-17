package uz.pdp.codingleague1.mapper;


import org.mapstruct.*;
import uz.pdp.codingleague1.dto.response.CompetitionResultResponse;
import uz.pdp.codingleague1.model.CompetitionResult;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CompetitionResultMapper {
    @Mapping(target = "competitionId", source = "competition.id")
    @Mapping(target = "competitionName", source = "competition.name")
    @Mapping(target = "teamId", source = "team.id")
    @Mapping(target = "teamName", source = "team.name")
    CompetitionResultResponse toResponse(CompetitionResult result);

    List<CompetitionResultResponse> toResponseList(List<CompetitionResult> results);
}
