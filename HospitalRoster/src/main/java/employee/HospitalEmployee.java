//finished
package employee;

public class HospitalEmployee {
    protected String name;
    protected int number;
    
    // Constructs a new HospitalEmployee obj
    public HospitalEmployee(String empName, int empNumber) {
        name = empName;
        number = empNumber;
    }
    //Sets name of HospitalEmployee obj
    public void setName(String name) {
        this.name = name;
    }
    //Returns name of HospitalEmployee obj
    public String getName() {
        return name;
    }
    //Sets number of HospitalEmployee obj
    public void setNumber(int num) {
        number = num;
    }
    //Returns number of  HospitalEmployee obj
    public int getNumber() {
        return number;
    }
    //"Work" method, nothing provided to input
    public void work() {
    }
    //Returns HospitalEmployee obj data in string format
    public String toString() {
        return "Employee name: " + name + "; Number: " + number;
    }
}
