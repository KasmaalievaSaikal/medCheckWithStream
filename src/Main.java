import database.GenerateId;
import enums.Gender;
import models.Department;
import models.Doctor;
import models.Hospital;
import models.Patient;
import service.*;
import service.impl.DepartmentServiceImpl;
import service.impl.DoctorServiceImpl;
import service.impl.HospitalServiceImpl;
import service.impl.PatientServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scannerForString = new Scanner(System.in);
        Scanner scannerForInt = new Scanner(System.in);
        HospitalService hospitalService = new HospitalServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        GenericService genericService = new DepartmentServiceImpl();
        PatientService patientService = new PatientServiceImpl();
        GenericService genericService1 = new PatientServiceImpl();
        DoctorService doctorService = new DoctorServiceImpl();
        GenericService genericService2 = new DoctorServiceImpl();

        boolean isTrue = true;

        while (isTrue) {

            System.out.println("""
                    1.Add hospital
                    2.Find hospital by id
                    3.Get all hospital
                    4.Get all patient from hospital
                    5.Delete hospital by id
                    6.Get all hospital by address
                    
                    7.Get all department by hospital
                    8.Find department by name
                    9.Add department
                    10.Remove by id department
                    11.Update by id department
                    
                    12.Add patient
                    13.Remove by id patient
                    14.Update by id patient
                    15.Add patients to hospital
                    16.Get patient by id
                    17.Get patient by age
                    18.Sort patients by age
                    
                    19.Find doctor by id
                    20.Assign doctor to department
                    21.Get all doctors by hospitalId
                    22.Get all doctors by departmentId
                    23.Add doctor
                    24.Remove by id doctor
                    25.Update by id doctor
                    26.Exit
                  
                    """);
            System.out.println("Select action: ");
            int choice = scannerForInt.nextInt();
            switch (choice) {

                case 1:
                    Hospital hospital = new Hospital();
                    hospital.setId(GenerateId.genHospitalId());
                    System.out.println("Write hospital name: ");
                    hospital.setHospitalName(scannerForString.nextLine());
                    System.out.println("Write address: ");
                    hospital.setAddress(scannerForString.nextLine());
                    System.out.println(hospitalService.addHospital(hospital));
                    break;

                case 2:
                    System.out.println("Write hospitalId: ");
                    System.out.println(hospitalService.findHospitalById(scannerForInt.nextLong()));
                    break;

                case 3:
                    System.out.println(hospitalService.getAllHospital());
                    break;

                case 4:
                    System.out.println("Write hospitalId: ");
                    System.out.println(hospitalService.getAllPatientFromHospital(scannerForInt.nextLong()));
                    break;

                case 5:
                    System.out.println("Write hospitalId: ");
                    System.out.println(hospitalService.deleteHospitalById(scannerForInt.nextLong()));
                    break;

                case 6:
                    System.out.println("Write address: ");
                    System.out.println(hospitalService.getAllHospitalByAddress(scannerForString.nextLine()));
                    break;

                case 7:
                    System.out.println("Write hospitalId: ");
                    System.out.println(departmentService.getAllDepartmentByHospital(scannerForInt.nextLong()));
                    break;

                case 8:
                    System.out.println("Write name: ");
                    System.out.println(departmentService.findDepartmentByName(scannerForString.nextLine()));
                    break;

                case 9:
                    Department department = new Department();
                    department.setId(GenerateId.genDepartmentId());
                    System.out.println("Write department name: ");
                    department.setDepartmentName(scannerForString.nextLine());
                    System.out.println("Write  hospitalid: ");
                    System.out.println(genericService.add(scannerForInt.nextLong(), department));
                    break;

                case 10:
                    System.out.println("Write departmentId: ");
                    genericService.removeById(scannerForInt.nextLong());
                    break;

                case 11:
                    Department department1 = new Department();
                    System.out.println("Write departmentId: ");
                    Long UpDepId = scannerForInt.nextLong();
                    System.out.println("Write department name: ");
                    department1.setDepartmentName(scannerForString.nextLine());
                    System.out.println(genericService.updateById(UpDepId, department1));
                    break;

                case 12:
                    Patient patient = new Patient();
                    patient.setId(GenerateId.genPatientId());
                    System.out.println("Write  first name: ");
                    patient.setFirstName(scannerForString.nextLine());
                    System.out.println("Write last name: ");
                    patient.setLastName(scannerForString.nextLine());
                    System.out.println("Write age: ");
                    patient.setAge(scannerForInt.nextInt());
                    System.out.println("Write gender: ");
                    String gender = scannerForString.nextLine();
                    if (gender.equals("FEMALE")) {
                        patient.setGender(Gender.FEMALE);
                    } else if (gender.equals("MALE")) {
                        patient.setGender(Gender.MALE);
                    }
                    System.out.println("Write hospitalId: ");
                    System.out.println(genericService1.add(scannerForInt.nextLong(), patient));
                    break;

                case 13:
                    System.out.println("Write patientId: ");
                    genericService1.removeById(scannerForInt.nextLong());
                    break;

                case 14:
                    Patient patient1 = new Patient();
                    System.out.println("Write patientId: ");
                    Long upPatId = scannerForInt.nextLong();
                    System.out.println("Write first name: ");
                    patient1.setFirstName(scannerForString.nextLine());
                    System.out.println("Write last name: ");
                    patient1.setLastName(scannerForString.nextLine());
                    System.out.println(genericService1.updateById(upPatId, patient1));
                    break;

                case 15:
                    List<Patient> patients = new ArrayList<>();
                    System.out.println("Write how many  doctors will you add?");
                    int count = scannerForInt.nextInt();
                    for (int i = 0; i < count; i++) {
                        Patient patient2 = new Patient();
                        patient2.setId(GenerateId.genPatientId());
                        System.out.println("Write first name: ");
                        patient2.setFirstName(scannerForString.nextLine());
                        System.out.println("Write last name: ");
                        patient2.setLastName(scannerForString.nextLine());
                        System.out.println("Write age: ");
                        patient2.setAge(scannerForInt.nextInt());
                        System.out.println("Write gender: ");
                        String gender2 = scannerForString.nextLine();
                        if (gender2.equals("FEMALE")) {
                            patient2.setGender(Gender.FEMALE);
                        } else if (gender2.equals("MALE")) {
                            patient2.setGender(Gender.MALE);
                        }
                        patients.add(patient2);
                    }

                    System.out.println("Write hospitalId: ");
                    patientService.addPatientsToHospital(scannerForInt.nextLong(), patients);
                    break;

                case 16:
                    System.out.println("Write patientId: ");
                    System.out.println(patientService.getPatientById(scannerForInt.nextLong()));
                    break;

                case 17:
                    System.out.println("Write age: ");

                    System.out.println(patientService.getPatientByAge());
                    break;

                case 18:
                    System.out.println("Select asc or desc: ");
                    System.out.println(patientService.sortPatientsByAge(scannerForString.nextLine()));
                    break;

                case 19:
                    System.out.println("Write doctorId: ");
                    System.out.println(doctorService.findDoctorById(scannerForInt.nextLong()));
                    break;

                case 20:
                    System.out.println("Write departmentId: ");
                    Long depId = scannerForInt.nextLong();
                    System.out.println("Write how many  doctors will you add?");
                    int countDocId = scannerForInt.nextInt();
                    List<Long> doctorsId = new ArrayList<>();
                    for (int i = 0; i < countDocId; i++) {
                        System.out.println("Write doctorsId: ");
                        Long docId = scannerForInt.nextLong();
                        doctorsId.add(docId);
                    }
                    doctorService.assignDoctorToDepartment(depId, doctorsId);
                    break;

                case 21:
                    System.out.println("Write hospitalId: ");
                    System.out.println(doctorService.getAllDoctorsByHospitalId(scannerForInt.nextLong()));
                    break;

                case 22:
                    System.out.println("Write departmentId: ");
                    System.out.println(doctorService.getAllDoctorsByDepartmentId(scannerForInt.nextLong()));
                    break;

                case 23:
                    Doctor doctor = new Doctor();
                    doctor.setId(GenerateId.genDoctorId());
                    System.out.println("Write first name: ");
                    doctor.setFirstName(scannerForString.nextLine());
                    System.out.println("Write last name: ");
                    doctor.setLastName(scannerForString.nextLine());
                    System.out.println("Write gender: ");
                    String gender1 = scannerForString.nextLine();
                    if (gender1.equals("FEMALE")) {
                        doctor.setGender(Gender.FEMALE);
                    } else if (gender1.equals("MALE")) {
                        doctor.setGender(Gender.MALE);
                    }
                    System.out.println("Write experience year");
                    doctor.setExperienceYear(scannerForInt.nextInt());
                    System.out.println("Write hospitalId: ");
                    System.out.println(genericService2.add(scannerForInt.nextLong(), doctor));
                    break;

                case 24:
                    System.out.println("Write doctorId: ");
                    genericService2.removeById(scannerForInt.nextLong());
                    break;

                case 25:
                    Doctor doctor1 = new Doctor();
                    System.out.println("Write doctorId: ");
                    Long upDocId = scannerForInt.nextLong();
                    System.out.println("Write first name: ");
                    doctor1.setFirstName(scannerForString.nextLine());
                    System.out.println("Write last name: ");
                    doctor1.setLastName(scannerForString.nextLine());
                    System.out.println(genericService2.updateById(upDocId, doctor1));
                    break;

                case 26:
                    isTrue = false;
                    System.out.println("Finish");
                    break;


            }
        }
    }
}
