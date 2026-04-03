import java.time.LocalDate;

public class Appointment {

    //Fields
private Doctor doctor;
private Patient patient;
private LocalDate appointmentDate;

//Constructor 

public Appointment(Doctor doctor,Patient patient, LocalDate appointmentDate) {

    this.doctor = doctor;

    this.patient = patient;
    
    this.appointmentDate = appointmentDate;

}

//Getters for the appointment attributes

public Doctor getDoctor() {

    return doctor;
}

public Patient getPatient() {

    return patient;
}

public LocalDate getAppointmentDate() {

    return appointmentDate;
}

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }




public void displayAppointmentInfo() {

    System.out.println("Appointment Date: " + appointmentDate);

    System.out.println("Doctor Information:");

    doctor.displayDoctorInfo();

    System.out.println("Patient Information:");

    patient.displayPatientInfo();
  } 


}