package dao.impl;

import dao.GenericDao;
import dao.PatientDao;
import database.Database;
import models.Hospital;
import models.Patient;
import myException.NotFoundException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PatientDaoImpl implements PatientDao, GenericDao<Patient> {
    @Override
    public String add(Long hospitalId, Patient patient) {
        Database.hospitals.stream()
                .filter(hos -> hos.getId().equals(hospitalId))
                .findFirst()
                .ifPresent(hospital -> hospital.getPatients().add(patient));
        return "Success";
    }

    @Override
    public void removeById(Long id) {
        Database.hospitals.stream()
                .forEach(hospital -> hospital.getPatients()
                        .removeIf(patient -> patient.getId().equals(id)));
        System.out.println("Patient with id " + id + " removed successfully!");

    }

    @Override
    public String updateById(Long id, Patient patient) {
        return Database.hospitals.stream()
                .flatMap(hospital -> hospital.getPatients().stream())
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(department -> {
                    department.setFirstName(patient.getFirstName());
                    return "Patient updated successfully!";
                })
                .orElse("Patient with id " + id + " not found!");
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        Hospital hospital = Database.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hospital not found!"));
        hospital.getPatients().addAll(patients);
        return "Patients added successfully!";
    }


    @Override
    public Patient getPatientById(Long id) {
        return Database.hospitals.stream()
                .flatMap(h -> h.getPatients().stream())
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Patient not found!"));
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        return Database.hospitals.stream()
                .flatMap(h -> h.getPatients().stream())
                .collect(Collectors.toMap(
                        Patient::getAge,
                        p -> p,
                        (existing, replacement) -> existing
                ));
    }


    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        return Database.hospitals.stream()
                .flatMap(h -> h.getPatients().stream())
                .sorted((p1, p2) -> {
                    if ("asc".equalsIgnoreCase(ascOrDesc)) {
                        return Integer.compare(p1.getAge(), p2.getAge());
                    } else {
                        return Integer.compare(p2.getAge(), p1.getAge());
                    }
                })
                .toList();
    }

}
