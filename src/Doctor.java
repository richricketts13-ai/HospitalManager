public class Doctor {
//Fields
    private String name;
    private int doctorId;
    private String specialization;

    //Constructor
    public Doctor(String name, int doctorId, String specialization) {
        this.name = name;
        this.doctorId = doctorId;
        this.specialization = specialization;

    }

    //Getters for the doctor attributes

    public String getName() {
        return name;
    }



    public int getDoctorId() {
        return doctorId;
    }



    public String getSpecialization() {
        return specialization;
    }

    public void displayDoctorInfo() {
        System.out.println("Doctor Name: " + name);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Specialization: " + specialization);
    }



    public void setDocName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }


}