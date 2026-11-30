import org.testng.annotations.Test;

public class GroupsTest {

    @Test(groups = {"smoke"})
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test(groups = {"regression"})
    public void searchTest() {
        System.out.println("Search Test");
    }

    @Test(groups = {"smoke", "regression"})
    public void cartTest() {
        System.out.println("Cart Test");
    }
}