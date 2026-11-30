import org.testng.annotations.Test;

public class InvocationCountTest {

    @Test(invocationCount = 3)
    public void loginTest() {
        System.out.println("Login Test Executed");
    }
}