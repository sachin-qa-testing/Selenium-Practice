import org.testng.annotations.Test;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BeforeSuiteTest {

    @BeforeSuite
    public void setUp() {
        System.out.println("Before Suite: Setup");
    }

    @Test
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test
    public void searchTest() {
        System.out.println("Search Test");
    }

    @AfterSuite
    public void tearDown() {
        System.out.println("After Suite: Cleanup");
    }
}