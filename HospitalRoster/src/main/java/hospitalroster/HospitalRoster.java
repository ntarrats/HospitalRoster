
package hospitalroster;
import employee.*;

public class HospitalRoster {

    public static void main(String[] args) {
        //testing HostpitalEmployee obj
        HospitalEmployee hosp_obj = new HospitalEmployee("Nick", 13230);
        System.out.println(hosp_obj);
        //testing Doctor obj
        Doctor doc1 = new Doctor("Riley", 135304, "Orthologist");
        System.out.println(doc1);
        //testing Surgeon obj
        Surgeon surg1 = new Surgeon("Scott", 136642, "Neuro", true);
        System.out.println(surg1);
        //testing Nurse obj
        Nurse nurse1 = new Nurse("Emily", 54332, 12);
        System.out.println(nurse1);
        //testing Administrator obj
        Administrator admin1 = new Administrator("Avery", 4432, "NICU");
        System.out.println(admin1);
        //testing Receptionist obj
        Receptionist recep1 = new Receptionist("Kelly", 65423, "Trauma Ward", true);
        System.out.println(recep1);
        //testing Janitor obj
        Janitor jan1 = new Janitor("Tom", 5432, "Maintenance", false);
        System.out.println(jan1);
    }
}
