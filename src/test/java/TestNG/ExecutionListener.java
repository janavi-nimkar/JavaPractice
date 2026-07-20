package TestNG;

import org.testng.IExecutionListener;

public class ExecutionListener implements IExecutionListener {

    @Override
    public void onExecutionStart() {
        System.out.println("Execution of test suite started.");
    }

    @Override
    public void onExecutionFinish() {
        System.out.println("Execution of test suite finished.");
    }
}
