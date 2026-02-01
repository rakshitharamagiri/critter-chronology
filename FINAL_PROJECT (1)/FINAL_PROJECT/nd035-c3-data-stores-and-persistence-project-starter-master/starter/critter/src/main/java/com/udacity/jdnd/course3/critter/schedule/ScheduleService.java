package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;

    public ScheduleService(ScheduleRepository scheduleRepository,
                           EmployeeRepository employeeRepository,
                           PetRepository petRepository) {
        this.scheduleRepository = scheduleRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
    }

    // CREATE
    public Schedule saveSchedule(Schedule schedule,
                                 List<Long> employeeIds,
                                 List<Long> petIds) {

        Set<Employee> employees =
                employeeRepository.findAllById(employeeIds)
                        .stream()
                        .collect(Collectors.toSet());

        Set<Pet> pets =
                petRepository.findAllById(petIds)
                        .stream()
                        .collect(Collectors.toSet());

        schedule.setEmployees(employees);
        schedule.setPets(pets);

        return scheduleRepository.save(schedule);
    }

    // READ
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public List<Schedule> getSchedulesForEmployee(Long employeeId) {
        return scheduleRepository.findByEmployeesId(employeeId);
    }

    public List<Schedule> getSchedulesForPet(Long petId) {
        return scheduleRepository.findByPetsId(petId);
    }

    public List<Schedule> getSchedulesForCustomer(Long customerId) {
        return scheduleRepository.findByPetsOwnerId(customerId);
    }
}
