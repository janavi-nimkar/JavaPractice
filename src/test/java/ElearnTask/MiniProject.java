package ElearnTask;

public class MiniProject {

    static String companyName;
    final int employeeId;
    String employeeName;
    double salary;

    MiniProject(int employeeId, String employeeName){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
    }

    double getSalary(double salary){
        this.salary=salary;
        return this.salary;
    }

    void display(){
        System.out.println("Company Name: " + companyName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        MiniProject.companyName=" J P Morgan";

        MiniProject emp1 = new MiniProject(101, "Janavi");
        emp1.getSalary(50000.01);
        emp1.display();

        MiniProject emp2 = new MiniProject(102, "Sanavi");
        emp2.getSalary(60000.20);
        emp2.display();

        MiniProject emp3 = new MiniProject(103, "Tanavi");
        emp3.getSalary(70000.57);
        emp3.display();


    }

}
