//finished
package employee;

public class Nurse extends HospitalEmployee {
    protected int numPatients;
    
    //Constructs a new Nurse obj
    public Nurse(String empName, int empNumber, int numPat) {
        super(empName, empNumber);
        numPatients = numPat;
    }
    //Sets numPatients var for Nurse obj
    public void setNumPatients(int num) {
        numPatients = num;
    }
    //Returns numPatients as int for Nurse obj
    public int getNumPatients() {
        return numPatients;
    }
    //"Assist" method, nothing to input
    public void assist() {
    }
    //Returns Nurse obj data in string format
    public String toString() {
        return super.toString() + "; Number of Patients: " + numPatients;
    }
}
