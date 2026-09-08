package recordC;

public record Employee(
        String name,
        int age,
        String department,
        double salary
) {
}
class getEmployeeDetails {
    public static void main(String[] args) {
        Employee employee = new Employee("Janavi", 25, "IT", 50000.0);
        System.out.println("Name: " + employee.name());
        System.out.println("Age: " + employee.age());
        System.out.println("Department: " + employee.department());
        System.out.println("Salary: " + employee.salary());

        Employee emp2 = new Employee("Rohit", 30, "HR", 60000.0);
        System.out.println("Name: " + emp2.name());
        System.out.println("Age: " + emp2.age());
        System.out.println("Department: " + emp2.department());
        System.out.println("Salary: " + emp2.salary());
    }
}
//class Manager extends Employee {
//    public Manager(String name, int age, String department, double salary) {
//        super(name, age, department, salary);
//    }
//
//    public void displayDetails() {
//        System.out.println("Manager Details:");
//        System.out.println("Name: " + name());
//        System.out.println("Age: " + age());
//        System.out.println("Department: " + department());
//        System.out.println("Salary: " + salary());
//    }
//}
