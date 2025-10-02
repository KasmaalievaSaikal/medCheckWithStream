package dao.impl;

import dao.DoctorDao;
import dao.GenericDao;
import database.Database;
import models.Department;
import models.Doctor;
import myException.NotFoundException;

import java.util.List;

public class DoctorDaoImpl implements DoctorDao, GenericDao<Doctor> {


    @Override
    public Doctor findDoctorById(Long id) {
        return Database.hospitals.stream()
                .flatMap(hos -> hos.getDoctors().stream())
                .filter(doc -> doc.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        Department department = Database.hospitals.stream()
                .flatMap(h -> h.getDepartments().stream())
                .filter(d -> d.getId().equals(departmentId))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Department not found!"));

        Database.hospitals.stream()
                .flatMap(h -> h.getDoctors().stream())
                .filter(doc -> doctorsId.contains(doc.getId()))
                .forEach(department.getDoctors()::add);

        return "Doctors assigned successfully!";
    }


    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        Database.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hospital not found"))
                .getDoctors();
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        return Database.hospitals.stream()
                .flatMap(h -> h.getDepartments().stream())
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .map(Department::getDoctors)
                .orElse(List.of());
    }


    @Override
    public String add(Long hospitalId, Doctor doctor) {
        Database.hospitals.stream().filter(hos -> hos.getId().equals(hospitalId))
                .findFirst()
                .ifPresent(hospital -> hospital.getDoctors().add(doctor));
        return "Success";
    }

    @Override
    public void removeById(Long id) {
        Database.hospitals.stream().forEach(hospital -> hospital.getDoctors()
                .removeIf(doctor -> doctor.getId().equals(id)));
        System.out.println("Doctor with id " + id + " removed successfully!");
    }

    @Override
    public String updateById(Long id, Doctor doctor) {
        return Database.hospitals.stream().flatMap(hospital -> hospital.getDoctors().stream())
                .filter(d -> d.getId().equals(id))
                .findFirst().map(d -> {doctor.setFirstName(doctor.getFirstName());
            return "Doctor updated successfully!";
        }).orElse("Doctor with id " + id + " not found!");
    }
}
