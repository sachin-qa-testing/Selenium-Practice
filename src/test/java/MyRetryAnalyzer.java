import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class MyRetryAnalyzer implements IRetryAnalyzer {

    int count = 0;

    public boolean retry(ITestResult result) {

        if (count < 1) {
            count++;
            System.out.println("Retrying: " + result.getName());
            return true;
        }

        return false;
    }
}