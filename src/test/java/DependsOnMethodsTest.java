import org.testng.annotations.Test;

public class DependsOnMethodsTest {

    @Test
    public void loginTest() {
        System.out.println("Login Test Passed");
    }

    @Test(dependsOnMethods = {"loginTest"})
    public void dashboardTest() {
        System.out.println("Dashboard Test Executed");
    }

    @Test(dependsOnMethods = {"dashboardTest"})
    public void logoutTest() {
        System.out.println("Logout Test Executed");
    }
}