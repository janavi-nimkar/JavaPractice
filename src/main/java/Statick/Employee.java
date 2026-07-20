package Statick;

public class Employee {
    int empid;
    String name;
    int salary;
    static String Company="Epam Systems";

    Employee(int empid, String name, int salary) {
        this.empid = empid;
        this.name = name;
        this.salary=salary;

    }

    void display(){
        System.out.println("Employee ID: " + empid+ " Name: "+name+" Salary: "+salary+" Company: "+Company);
    }

    public static void main(String args[]){
        Employee e = new Employee(101,"Janavi",90000);
        e.display();
    }

}
