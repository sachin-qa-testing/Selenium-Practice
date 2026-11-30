import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryTest {

    @Test(
        retryAnalyzer = MyRetryAnalyzer.class,
        groups = {"smoke"}
    )
    public void loginTest() {

        System.out.println("Login Test Executed");

        Assert.fail("Testing Retry Analyzer");
    }
}