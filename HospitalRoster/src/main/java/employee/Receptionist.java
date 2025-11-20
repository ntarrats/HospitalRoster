
package employee;

public class Receptionist extends Administrator {
    protected boolean answering;
    
    //Constructs a new Receptionist obj
    public Receptionist(String empName, int empNumber, String dep, boolean answ) {
        super(empName, empNumber, dep);
        answering = answ;
    }
    //Sets answering var for Receptionist obj
    public void setIsAnswering(boolean flag) {
        answering = flag;
    }
    //Returns answering var for Receptionist obj
    public boolean getIsAnswering() {
        return answering;
    }
    //"answer" method, nothing to input
    public void answer() {
    }
    //Returns Receptionist obj data in string format
    public String toString() {
        return super.toString() + "; Answering?: " + answering;
    }
}
