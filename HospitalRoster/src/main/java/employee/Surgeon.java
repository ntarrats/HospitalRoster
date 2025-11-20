//finished
package employee;

public class Surgeon extends Doctor {
    protected boolean operating;
    
    //Constructs new Surgeon obj
    public Surgeon(String empName, int empNumber, String spec, boolean oper) {
        super(empName, empNumber, spec);
        operating = oper;
    }
    //Sets operating var for Surgeon obj
    public void setIsOperating(boolean flag) {
        operating = flag;
    }
    //Returns operating boolean for Surgeon obj
    public boolean getIsOperating() {
        return operating;
    }
    //"Operate" method, nothing to input
    public void operate() {
    }
    //Returns Surgeon obj data in string format
    public String toString() {
        return super.toString() + "; Operating: " + operating;
    }
}
