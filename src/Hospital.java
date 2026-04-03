import java.time.LocalDate;
import java.util.ArrayList;


public class Hospital {
    //Fields 
    private ArrayList<Doctor> doctors;

    private ArrayList<Patient> patients;

    private ArrayList<Appointment> appointments;

    int docIdCounter = 1566;
    int patIdCounter = 1001;

    //Constructor
    public Hospital() {

        this.doctors = new ArrayList<>();

        this.patients = new ArrayList<>();

        this.appointments = new ArrayList<>();
    }

    //Methods to add doctors, patients, and appointments

    public void addDoctor(String name, String specialization) {

        if (name == null || name.isEmpty() || specialization == null || specialization.isEmpty()) {

            System.out.println("Invalid doctor information. Name and specialization cannot be empty.");

            return;
        }

        
        
        docIdCounter++;

        Doctor doctor = new Doctor(name, docIdCounter, specialization);
        
        for (Doctor d: doctors) {

            if (d.getDoctorId() == doctor.getDoctorId()) {

                System.out.println("Doctor with ID " + doctor.getDoctorId() + " already exists. Cannot add duplicate doctor.");

                return;
            } 
            
          }
          
          doctors.add(doctor);

          System.out.println("Doctor added successfully: " + doctor.getName());
          System.out.println("Doctors in system: " + doctors.size());
        
}






public void addPatient(String name, int age) {

    if (name == null || name.isEmpty() || age <= 0) {

        System.out.println("Invalid patient information. Name cannot be empty and age must be greater than 0.");

        return;
    }
    
    patIdCounter++;

    Patient patient = new Patient(name, patIdCounter, age);
    
    for (Patient p: patients) {

        if (p.getPatientId() == patient.getPatientId()) {

            System.out.println("Patient with ID " + patient.getPatientId() + " already exists. Cannot add duplicate patient.");

            return;
        } 
    }
    
    patients.add(patient);

    System.out.println("Patient added successfully: " + patient.getName());
    System.out.println("Patients in system: " + doctors.size());

}







    public void addAppointment(int doctorId, int patientId, LocalDate appointmentDate) {

    Doctor doctor = findDoctorById(doctorId);
    Patient patient = findPatientById(patientId);

    if (doctor == null) {
        System.out.println("Error: Doctor not found.");
        return;
    }

    if (patient == null) {
        System.out.println("Error: Patient not found.");
        return;
    }

    if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
        System.out.println("Error: Invalid appointment date.");
        return;
    }

    for (Appointment appt: this.appointments) {
        if (appt.getDoctor().getDoctorId() == doctorId && appt.getPatient().getPatientId() == patientId && appt.getAppointmentDate().equals(appointmentDate)) {
            System.out.println("Appointment already exists.");
            return;
        }
    }
    Appointment appointment = new Appointment(doctor, patient, appointmentDate);

    appointments.add(appointment);

    System.out.println("Appointment added successfully.");

    System.out.println("Appointments in system: " + appointments.size());
}
    

    




public Patient findPatientByName(String name) {

    if (name == null || name .trim().isEmpty()) {

        System.out.println("Name can't be empty or null.");
        return null;
    }
    else if (this.patients.isEmpty()) {

        System.out.println("No patients avaiable currently");
        return null;
    }
    System.out.println("Searching for Patient");

    for (Patient p: this.patients) {

        if (p.getName().equalsIgnoreCase(name)) {
            
            return p;
        }
    }
    System.out.println("Patient " + name + "not found.");

    return null;
}







public Doctor findDoctorByName(String name) {

    if (name == null || name .trim().isEmpty()) {

        System.out.println("Name can't be empty or null.");
        return null;
    }
    else if (this.doctors.isEmpty()) {

        System.out.println("No doctors avaiable currently");
        return null;
    }
    System.out.println("Searching for Doctor");

    for (Doctor d: this.doctors) {

        if (d.getName().equalsIgnoreCase(name)) {
            
            return d;
        }
    }
    System.out.println("Doctor " + name + "not found.");

    return null;
}




public Doctor findDoctorById(int doctorId) {

    if (doctorId <= 0) {

        System.out.println(" Error Invalid doctor ID.");

        return null;
    }

    for (Doctor doctor : doctors) {

        if (doctor.getDoctorId() == doctorId) {

            return doctor;
        }
    }
    System.out.println("Doctor with ID " + doctorId + " not found.");

    return null; // Doctor not found
}





public Patient findPatientById(int patientId) {

    if (patientId <= 0) {

        System.out.println("Error Invalid patient ID.");

        return null;
    }

    for (Patient patient : patients) {

        if (patient.getPatientId() == patientId) {

            return patient;
        }
    }
    System.out.println("Patient with ID " + patientId + " not found.");

    return null; // Patient not found
}





public void displayDoctors() {

    if (doctors.isEmpty()) {

        System.out.println("No doctors available.");

        return;
    }
    System.out.println("Doctors:");

    for (Doctor doctor : doctors) {

        doctor.displayDoctorInfo();

        System.out.println();
    }

}  






    public void displayPatients() {

        if (patients.isEmpty()) {

            System.out.println("No patients available.");

            return;
        }
        System.out.println("Patients:");

        for (Patient patient : patients) {

            patient.displayPatientInfo();

            System.out.println();
        }
    }






    public void displayAppointments() {

        if (appointments.isEmpty()) {

            System.out.println("No appointments scheduled.");

            return;
        }
        System.out.println("Appointments:");

        for (Appointment appointment : appointments) {

            appointment.displayAppointmentInfo();

            System.out.println();
        }
    }



    public void removeDoctor(int doctorId) {

        for (int i = 0;i < this.doctors.size(); i++) {
            if (this.doctors.get(i).getDoctorId() == doctorId) {
                this.doctors.remove(i);
                System.out.println("Doctor Successfully removed");
                return;
            }
            
        }
        System.out.println("Doctor with ID  not found.");
    }

    public void removePatient(int patientId) {

        for (int i = 0; i < this.patients.size(); i++) {
            if (this.patients.get(i).getPatientId() == patientId) {
                this.patients.remove(i);
                System.out.println("Patient Successfully removed");
                return;
            }
        }
        System.out.println("Patient with ID  not found.");
    }

    public void removeAppointment(int doctorId,int patientId, LocalDate appointmentDate) {

        for (int i = 0; i < this.appointments.size(); i++) {
            if (appointments.get(i).getDoctor().getDoctorId() == doctorId && appointments.get(i).getPatient().getPatientId() == patientId && appointments.get(i).getAppointmentDate().equals(appointmentDate)) {
                this.appointments.remove(i);
                System.out.println("Appointment Successfully removed");
                return;
            }
            
        }
      
                System.out.println("Error: Appointment not found.");
                

        }

        public void updateDoctor(int doctorId, String newName, String newSpecialization) {

            boolean updated = false;
            
         Doctor doc = findDoctorById(doctorId);
         if (doc == null) {
             System.out.println("Error: Doctor not found.");
             return;
         } 
         if (newName != null && !newName.isEmpty()) {
             doc.setDocName(newName);
             updated = true;

         }
         if (newSpecialization != null && !newSpecialization.isEmpty()) {
             doc.setSpecialization(newSpecialization);
             updated = true;
         }
         if (updated == true) {
             System.out.println("Doctor information updated successfully.");
         } else {
             System.out.println("No changes made to doctor information.");
         }


        }




        public void updatePatient(int patientId, String name, int age) {

            boolean updated = false;
            Patient pat = findPatientById(patientId);

            if (pat == null) {
                System.out.println("Error: Patient not found.");
                return;
            }
            if (name != null && !name.isEmpty()) {
                pat.setPatientName(name);
                updated = true;
            }
            if (age > 0) {
                pat.setPatientAge(age);
                updated = true;
            }
            if (updated == true) {
                System.out.println("Patient information updated successfully.");
            } else {
                System.out.println("No changes made to patient information.");
            }



        }





        public void updateAppointment(int olddoctorId, int oldpatientId, LocalDate oldappointmentDate, int newdoctorId, int newpatientId, LocalDate newappointmentDate) {

            if (newappointmentDate == null) {
                System.out.println("Error: Invalid new appointment date.");
                return;
            }
            
            

            Patient newPatient = findPatientById(newpatientId);
            Doctor newDoctor = findDoctorById(newdoctorId);


            if (newPatient == null) {
                System.out.println("Error: New patient not found.");
                return;
            }
            if (newDoctor == null){
                System.out.println("Error: New doctor not found.");
                return;
            }

            for(int i = 0; i < this.appointments.size(); i++) {

                if (this.appointments.get(i).getDoctor().getDoctorId() == olddoctorId && this.appointments.get(i).getPatient().getPatientId() == oldpatientId && this.appointments.get(i).getAppointmentDate().equals(oldappointmentDate)) {

                    this.appointments.get(i).setDoctor(newDoctor);
                    this.appointments.get(i).setPatient(newPatient);
                    this.appointments.get(i).setAppointmentDate(newappointmentDate);
                    
                    System.out.println("Appointment updated successfully.");
                    return;

                }

            }
            System.out.println("Error: Appointment not found.");



        }

        















    }



    
















































