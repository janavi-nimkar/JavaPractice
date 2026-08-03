package ElearnTask;

import org.junit.runner.RunWith;

public class testd {

//    import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;
//import org.junit.runner.RunWith;
//
//    @RunWith(Cucumber.class)
//    @CucumberOptions(
//            features = "src/test/resources/features",
//            glue = "stepdefinitions",
//            plugin = {
//                    "pretty",
//                    "html:target/cucumber-report.html",
//                    "json:target/cucumber.json"
//            },
//            tags = "@Smoke",
//            monochrome = true
//    )
    public class TestRunner {
    }


    @FunctionalInterface
    interface Janavi{
          void Dance();
//          int age();

    }



    class Parent {

        final void display() {
            System.out.println("Parent Method");
        }
    }

    class Child extends Parent {

//         void display() {}   // Compile-time Error
    }
}


