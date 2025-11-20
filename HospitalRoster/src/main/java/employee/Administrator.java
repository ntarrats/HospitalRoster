//finished
package employee;

public class Administrator extends HospitalEmployee {
    protected String department;
    
    //Constructs a new Administrator obj
    public Administrator(String empName, int empNumber, String dep) {
        super(empName, empNumber);
        department = dep;
    }
    //Sets department var for Administrator obj
    public void setDepartment(String dep) {
        department = dep;
    }
    //Returns department var for Administrator obj
    public String getDepartment() {
        return department;
    }
    //"Administrate" method, nothing to input
    public void administrate() {
    }
    //Returns Administrator obj data in string format
    public String toString() {
        return super.toString() + "; Department: " + department;
    }
}
