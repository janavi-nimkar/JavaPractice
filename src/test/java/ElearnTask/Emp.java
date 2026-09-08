package ElearnTask;

public class Emp {
     int id;
     String name;
     String company;

     public Emp(int id, String name){
         this.id=id;
         this.name=name;
     }

     public String setCompany(String company){
         this.company=company;
            return company;
     }

     void display(){
         System.out.println("Id : " + id);
         System.out.println("Name : " + name);
         System.out.println("Company : " + company);
     }

    public static void main(String[] args) {
        Emp emp=new Emp(101, "Janavi");
        emp.setCompany("Epam");
        emp.display();

        emp = new Emp(102, "John");
        emp.setCompany("Google");
        emp.display();

    }
}
