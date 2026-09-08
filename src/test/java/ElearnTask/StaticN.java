package ElearnTask;

public class StaticN {

    static int companyID = 100;
    int employeeId;

    public static void main(String[] args) {
        StaticN.companyID= 500;
        StaticN obj1 = new StaticN();
        obj1.employeeId=1;
        System.out.println("Company: " + StaticN.companyID + ", Employee ID: " + obj1.employeeId);

        StaticN obj2 = new StaticN();
        obj2.employeeId = 2;
        System.out.println("Company: " + StaticN.companyID + ", Employee ID: " + obj2.employeeId);

    }
}
