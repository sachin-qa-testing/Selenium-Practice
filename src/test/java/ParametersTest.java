import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class ParametersTest {

    @Test(groups = {"smoke"})
    @Parameters({"username", "password"})
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }
}