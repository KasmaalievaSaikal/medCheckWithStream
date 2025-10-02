package dao.impl;

import dao.HospitalDao;
import database.Database;
import models.Hospital;
import models.Patient;
import myException.NotFoundException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HospitalDaoImpl implements HospitalDao {

    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitals.add(hospital);
        return "Success";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        return Database.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hospital not found!"));
    }


    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitals
                .stream().toList();
    }


    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        Hospital hospital = Database.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hospital not found!"));

        return hospital.getPatients();
    }

    @Override
    public String deleteHospitalById(Long id) {
        Hospital hospital = Database.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hospital not found"));

        Database.hospitals.remove(hospital);
        return "Hospital deleted success";
    }


    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        return Database.hospitals.stream()
                .filter(h -> h.getAddress().equals(address))
                .collect(Collectors.toMap(
                        Hospital::getHospitalName,
                        h -> h
                ));


    }
}
