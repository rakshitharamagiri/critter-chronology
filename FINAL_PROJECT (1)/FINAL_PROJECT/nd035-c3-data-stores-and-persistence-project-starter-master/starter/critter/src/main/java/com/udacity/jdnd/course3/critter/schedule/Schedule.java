    package com.udacity.jdnd.course3.critter.schedule;

    import jakarta.persistence.*;
    import java.time.LocalDate;
    import java.util.Set;

    import com.udacity.jdnd.course3.critter.pet.Pet;
    import com.udacity.jdnd.course3.critter.user.Employee;
    import com.udacity.jdnd.course3.critter.user.EmployeeSkill;

    @Entity
    public class Schedule {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDate date;

        @ManyToMany
        private Set<Employee> employees;

        @ManyToMany
        private Set<Pet> pets;

        @ElementCollection
        @Enumerated(EnumType.STRING)
        private Set<EmployeeSkill> activities;

        // getters and setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public LocalDate getDate() {
            return date;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public Set<Employee> getEmployees() {
            return employees;
        }

        public void setEmployees(Set<Employee> employees) {
            this.employees = employees;
        }

        public Set<Pet> getPets() {
            return pets;
        }

        public void setPets(Set<Pet> pets) {
            this.pets = pets;
        }

        public Set<EmployeeSkill> getActivities() {
            return activities;
        }

        public void setActivities(Set<EmployeeSkill> activities) {
            this.activities = activities;
        }
    }
