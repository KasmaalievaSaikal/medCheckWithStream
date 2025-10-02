package dao.impl;

import dao.DepartmentDao;
import dao.GenericDao;
import database.Database;
import models.Department;
import myException.NotFoundException;
import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao, GenericDao<Department> {

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        return Database.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hospital not found "))
                .getDepartments();
    }

    @Override
    public Department findDepartmentByName(String name) {
        return Database.hospitals.stream()
                .flatMap(hos -> hos.getDepartments().stream())
                .filter(dep -> dep.getDepartmentName().equals(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String add(Long hospitalId, Department department) {
        Database.hospitals.stream()
                .filter(hos -> hos.getId().equals(hospitalId))
                .findFirst()
                .ifPresent(hospital -> hospital.getDepartments().add(department));
        return "Success";
    }

    @Override
    public void removeById(Long id) {
        Database.hospitals.stream()
                .forEach(hospital -> hospital.getDepartments()
                        .removeIf(department -> department.getId().equals(id)));
        System.out.println("Department with id " + id + " removed successfully!");
    }


    @Override
    public String updateById(Long id, Department newDepartment) {
        return Database.hospitals.stream()
                .flatMap(hospital -> hospital.getDepartments().stream()) // получаем все департаменты из всех больниц
                .filter(department -> department.getId().equals(id))     // ищем по id
                .findFirst()                                            // берём первый найденный
                .map(department -> {
                    department.setDepartmentName(newDepartment.getDepartmentName());
                    return "Department updated successfully!";
                })
                .orElse("Department with id " + id + " not found!");
    }

}

