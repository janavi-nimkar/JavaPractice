package ElearnTask;

public class FinalExample {

    final int empId;
    String name;
//    private int epmId;

    public FinalExample(int empId) {
        this.empId = empId;
    }

    public static void main(String[] args) {
        FinalExample obj = new FinalExample(101);
        obj.name = "Janavi";
        System.out.println("Employee ID: " + obj.empId);
        System.out.println("Employee Name: " + obj.name);

        // obj.epmId = 20; // This would cause a compilation error since empId is final
    }
}
