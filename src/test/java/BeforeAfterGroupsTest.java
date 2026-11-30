import org.testng.annotations.Test;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.AfterGroups;

public class BeforeAfterGroupsTest {

    @BeforeGroups("smoke")
    public void beforeSmoke() {
        System.out.println("Before Smoke Group");
    }

    @Test(groups = {"smoke"})
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test(groups = {"smoke"})
    public void dashboardTest() {
        System.out.println("Dashboard Test");
    }

    @AfterGroups("smoke")
    public void afterSmoke() {
        System.out.println("After Smoke Group");
    }
}