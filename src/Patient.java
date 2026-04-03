public class Patient {

    private String name;
    private int patientId;
    private int age;

    public Patient(String name, int patientId, int age) {
        this.name = name;
        this.patientId = patientId;
        this.age = age;
    }

    //Getters for the patient attributes

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public int getPatientId(){
        return patientId;
    }

    public void displayPatientInfo(){
        System.out.println("Patient Name: " + name);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Age: " + age);
    }

    public void setPatientAge(int age){
        this.age = age;
    }

    public void setPatientName(String name){
        this.name = name;
    }

    



    

  

}