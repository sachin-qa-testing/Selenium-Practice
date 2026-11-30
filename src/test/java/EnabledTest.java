import org.testng.annotations.Test;

public class EnabledTest {

    @Test
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test(enabled = false)
    public void searchTest() {
        System.out.println("Search Test");
    }

    @Test
    public void logoutTest() {
        System.out.println("Logout Test");
    }
}