import org.testng.annotations.Test;

public class ParallelExecutionTest {

    @Test(
        invocationCount = 4,
        threadPoolSize = 2,
        groups = {"smoke"}
    )
    public void loginTest() {

        System.out.println(
            "Login Test running on: "
            + Thread.currentThread().getId()
        );
    }
}