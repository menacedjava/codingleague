package uz.pdp.codingleague1.mapper;

import org.mapstruct.*;
import uz.pdp.codingleague1.dto.request.CompetitionRequest;
import uz.pdp.codingleague1.dto.response.CompetitionResponse;
import uz.pdp.codingleague1.model.Competition;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CompetitionMapper {

    @Mapping(target = "status", expression = "java(competition.getStatus().name())")
    CompetitionResponse toResponse(Competition competition);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "results", ignore = true)
    Competition toEntity(CompetitionRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "results", ignore = true)
    void updateEntity(CompetitionRequest request, @MappingTarget Competition competition);

    List<CompetitionResponse> toResponseList(List<Competition> competitions);
}
