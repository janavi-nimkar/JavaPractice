package ElearnTask;

public class Login {

    void login(String email, String password){
        System.out.println("Email: "+email+" Password: "+password);
    }

    void login(long mobile, String password){
        System.out.println(" Mobile Login ");
    }

    public static void main(String[] args) {

        Google gog = new Google();
        gog.login("gmail.com", "mail003");


        Login log = new Login();
        log.login("gmail.com", "mail123");
        log.login(123,"Mobile");

    }
}

