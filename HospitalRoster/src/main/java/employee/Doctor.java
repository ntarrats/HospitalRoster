//finished
package employee;

public class Doctor extends HospitalEmployee {
    protected String specialty;
    
    //Constructs a new Doctor obj
    public Doctor(String empName, int empNumber, String spec) {
        super(empName, empNumber);
        specialty = spec;
    }
    //Sets specialty var for Doctor obj
    public void setSpecialty(String spec) {
        specialty = spec;
    }
    //Returns specialty as string for Doctor obj
    public String getSpecialty() {
        return specialty;
    }
    //"Diagnose" method, nothing to input
    public void diagnose() {
    }
    // Returns Doctor obj data in string format
    public String toString() {
        return super.toString() + "; Specialty: " + specialty;
    }
}
