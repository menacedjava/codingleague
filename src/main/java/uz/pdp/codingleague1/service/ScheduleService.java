package uz.pdp.codingleague1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.codingleague1.dto.request.ScheduleRequest;
import uz.pdp.codingleague1.dto.response.ScheduleResponse;
import uz.pdp.codingleague1.exeption.ResourceNotFoundException;
import uz.pdp.codingleague1.mapper.ScheduleMapper;
import uz.pdp.codingleague1.model.Schedule;
import uz.pdp.codingleague1.repository.ScheduleRepository;

import java.util.stream.Collectors;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;

    @Transactional(readOnly = true)
    public List<ScheduleResponse> getAllSchedules() {
        return scheduleRepository.findAllByOrderByDateAsc().stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ScheduleResponse getScheduleById(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));
        return scheduleMapper.toResponse(schedule);
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> getSchedulesByStatus(Schedule.Status status) {
        return scheduleRepository.findByStatus(status).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ScheduleResponse createSchedule(ScheduleRequest request) {
        Schedule schedule = scheduleMapper.toEntity(request);
        schedule = scheduleRepository.save(schedule);
        return scheduleMapper.toResponse(schedule);
    }

    @Transactional
    public ScheduleResponse updateSchedule(Long id, ScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));

        scheduleMapper.updateEntity(request, schedule);
        schedule = scheduleRepository.save(schedule);
        return scheduleMapper.toResponse(schedule);
    }

    @Transactional
    public void deleteSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));
        scheduleRepository.delete(schedule);
    }
}
