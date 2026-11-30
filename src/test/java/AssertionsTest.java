import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsTest {

    @Test(groups = {"smoke"})
    public void elementTest() {

        String element = "Login Button";

        Assert.assertNotNull(element);

        System.out.println("Element Found");
    }
}