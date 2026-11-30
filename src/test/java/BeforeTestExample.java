import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class BeforeTestExample {

    @BeforeTest
    public void setUp() {
        System.out.println("Before Test: Setup");
    }

    @Test
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test
    public void searchTest() {
        System.out.println("Search Test");
    }

    @AfterTest
    public void tearDown() {
        System.out.println("After Test: Cleanup");
    }
}