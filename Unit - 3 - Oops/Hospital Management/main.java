import java.util.*;

class Hospital{
    String hospitalName;
    String location;

    Hospital(String hospitalName, String location){
        this.hospitalName = hospitalName;
        this.location = location;
    }

    void displayHospitalInfo(){
        System.out.println("Hospital Details:");
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Location: " + location);
    }
}

class Doctor extends Hospital{
    String doctorName;
    String specialization;

    public Doctor(String hospitalName, String location, String doctorName, String specialization){
        super(hospitalName, location);
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    public void displayDoctorInfo(){
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Specialization: " + specialization);
    }
}

class Patient extends Hospital{
    String patientName;
    int age;

    public Patient(String hospitalName, String location, String patientName, int age){
        super(hospitalName, location);
        this.patientName = patientName;
        this.age = age;
    }

    public void displayPatientInfo(){
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
    }
}

public class Solution {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter the hospital name:");
        String hospitalName = s.nextLine();

        System.out.println("Enter the hospital location:");
        String location = s.nextLine();

        System.out.println("Enter the type (Doctor/Patient):");
        String type = s.nextLine();

        if(type.equals("Doctor")){
            System.out.println("Enter the doctor name:");
            String doctorName = s.nextLine();

            System.out.println("Enter the specialization:");
            String specialization = s.nextLine();

            Doctor d = new Doctor(hospitalName, location, doctorName, specialization);
            d.displayHospitalInfo();
            d.displayDoctorInfo();
        }
        else if(type.equals("Patient")){
            System.out.println("Enter the patient name:");
            String patientName = s.nextLine();

            System.out.println("Enter the patient age:");
            int age = s.nextInt();

            Patient p = new Patient(hospitalName, location, patientName, age);
            p.displayHospitalInfo();
            p.displayPatientInfo();
        }
        else{
            System.out.println("Invalid type.");
        }
    }
}