
package employee;

public class Janitor extends Administrator {
    protected boolean sweeping;
    
    //Constructs a new Janitor obj
    public Janitor (String empName, int empNumber, String dep, boolean sweepingFlag) {
        super(empName, empNumber, dep);
        sweeping = sweepingFlag;
    }
    //Sets sweeping var for Janitor obj
    public void setIsSweeping(boolean flag) {
        sweeping = flag;
    }
    //Returns sweeping var for Janitor obj
    public boolean getIsSweeping() {
        return sweeping;
    }
    //"sweep" method, nothing to input
    public void sweep() {
    }
    //Returns a string with data from Janitor class + parent classes
    public String toString() {
        return super.toString() + "; Sweeping?: " + sweeping;
    }
}
