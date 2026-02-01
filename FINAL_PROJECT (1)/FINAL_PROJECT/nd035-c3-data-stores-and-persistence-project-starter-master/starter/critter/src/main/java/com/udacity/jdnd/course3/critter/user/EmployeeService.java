package com.udacity.jdnd.course3.critter.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDTO saveEmployee(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setSkills(dto.getSkills());
        employee.setDaysAvailable(dto.getDaysAvailable());

        return convertToDTO(employeeRepository.save(employee));
    }

    public EmployeeDTO getEmployee(Long employeeId) {
        return convertToDTO(employeeRepository.findById(employeeId).orElseThrow());
    }


    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }



    public void setAvailability(Set<DayOfWeek> days, Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow();
        employee.setDaysAvailable(days);
        employeeRepository.save(employee);
    }


    public List<EmployeeDTO> findEmployeesForService(EmployeeRequestDTO request) {
        return employeeRepository.findAll()
                .stream()
                .filter(e ->
                        e.getDaysAvailable().contains(request.getDate().getDayOfWeek()) &&
                                e.getSkills().containsAll(request.getSkills())
                )
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    private EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setSkills(employee.getSkills());
        dto.setDaysAvailable(employee.getDaysAvailable());
        return dto;
    }
}
