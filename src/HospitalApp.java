import java.time.LocalDate;
import java.util.Scanner;
public class HospitalApp {
    public static void main(String[] args) {

        runMenu();
        




    }
    











    
    public static void runMenu() {

    Scanner input = new Scanner(System.in);

    Hospital hospital = new Hospital();

    int choice = 0;
    
    
    while (true) { 

        System.out.println("/Hospital Management System/");
        System.out.println("1. Add Doctor");
        System.out.println("2. Add Patient");
        System.out.println("3. Add Appointment");
        System.out.println("4. Display Doctors");
        System.out.println("5. Display Patients");
        System.out.println("6. Display Appointments");
        System.out.println("7. Update Doctor");
        System.out.println("8. Update Patient");
        System.out.println("9. Update Appointment");
        System.out.println("10. Remove Doctor");
        System.out.println("11. Remove Patient");
        System.out.println("12. Remove Appointment");
        System.out.println("13. Exit");

        System.out.print("Enter your choice: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            input.next();
            continue;
        }

        choice = input.nextInt();

        input.nextLine();// clear the buffer

        switch (choice) {
            case 1 -> {

                System.out.println("Enter Doctor Name:");
                String name = input.nextLine();

                System.out.println("Enter Doctor Specialization: ");
                String specialization = input.nextLine();

                hospital.addDoctor(name, specialization);
               
             }
             case 2 -> {

                System.out.println("Enter Patient Name: ");
                String name = input.nextLine();

                System.out.println("Enter Patient Age: ");
                int age = input.nextInt();
                input.nextLine();

                hospital.addPatient(name, age);
                
             }
             case 3 -> {

                System.out.println("Enter Appointment Date:(YYYY-MM-DD)");
                String Dateinput = input.nextLine();
                LocalDate appointmentDate = LocalDate.parse(Dateinput);

                System.out.println("Enter Doctor ID: ");
                int doctorId = input.nextInt();
                input.nextLine();

                System.out.println("Enter Patient ID: ");
                int patientId = input.nextInt();
                input.nextLine();

                hospital.addAppointment(doctorId, patientId, appointmentDate);
               
             }

             case 4 ->{
                hospital.displayDoctors();
             }
             case 5 ->{
                hospital.displayPatients();
             }
             case 6 ->{
                hospital.displayAppointments();
             }
             case 7 ->{

                System.out.println("Enter Doctor ID: ");
                int doctorId = input.nextInt();
                input.nextLine();

                System.out.println("Enter New Name: ");
                String newName = input.nextLine();

                System.out.println("Enter New Specialization: ");
                String newSpecialization = input.nextLine();

                hospital.updateDoctor(doctorId, newName, newSpecialization);

             }
             case 8 ->{

                System.out.println("Enter Patient ID: ");
                int patientId = input.nextInt();
                input.nextLine();

                System.out.println("Enter New Name: ");
                String newName = input.nextLine();

                System.out.println("Enter New Age: ");
                int newAge = input.nextInt();
                input.nextLine();

                hospital.updatePatient(patientId, newName, newAge);

             }
             case 9 ->{

                System.out.println("Enter Current Doctor ID: ");
                int olddoctorId = input.nextInt();
                input.nextLine();

                System.out.println("Enter Current Patient ID: ");
                int oldpatientId = input.nextInt();
                input.nextLine();

                System.out.println("Enter Current Appointment Date: ");
                String Dateinput = input.nextLine();
                LocalDate oldAppointmentDate = LocalDate.parse(Dateinput);

                System.out.println("Enter New Doctor ID: ");
                int newdoctorId = input.nextInt();
                input.nextLine();

                System.out.println("Enter New Patient ID: ");
                int newpatientId = input.nextInt();
                input.nextLine();

                System.out.println("Enter New Appointment Date: ");
                String Date = input.nextLine();
                LocalDate newAppointmentDate = LocalDate.parse(Date);


                hospital.updateAppointment(olddoctorId, oldpatientId, oldAppointmentDate, newdoctorId, newpatientId, newAppointmentDate);
                
             }
             case 10 ->{

                System.out.println("Enter Doctor ID:");
                int doctorId = input.nextInt();
                input.nextLine();

                hospital.removeDoctor(doctorId);
                
                
             }
             case 11 ->{

                System.out.println("Enter Patient ID:");
                int patientId = input.nextInt();
                input.nextLine();

                hospital.removePatient(patientId);
                 
             }
             case 12 ->{
                System.out.println("Enter Doctor ID:");
                int doctorId = input.nextInt();
                input.nextLine();

                System.out.println("Enter Patient ID:");
                int patientId = input.nextInt();
                input.nextLine();

                System.out.println("Enter Appointment Date (YYYY-MM-DD):");
                String Date = input.nextLine();
                LocalDate appointmentDate = LocalDate.parse(Date);

                hospital.removeAppointment(doctorId, patientId, appointmentDate);
             }
             case 13 ->{
                return;
             }
             default -> {
                System.out.println("Invalid choice. Please try again.");
             }
             

        
             
                
        }
    



       
    }

    





}














}
