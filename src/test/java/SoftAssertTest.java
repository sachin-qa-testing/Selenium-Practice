import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {

    @Test(groups = {"smoke"})
    public void loginTest() {

        SoftAssert soft = new SoftAssert();

        soft.assertEquals("Home Page", "Home Page");
        soft.assertTrue(true);
        soft.assertEquals("Login", "Dashboard");

        System.out.println("All checks executed");

        soft.assertAll();
    }
}