
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FlakyTests {

    private static int sharedCounter = 0;

    // 1. Timing-related failure
    @Test
    public void timingTest() throws InterruptedException {
        Thread.sleep(100);
        boolean operationCompleted = false;

        Thread.sleep(200);

        Assert.assertTrue(
                operationCompleted,
                "Operation was not completed"
        );
    }

    // 2. Shared-state failure
    @Test
    public void sharedStateTest() {
        sharedCounter++;

        Assert.assertEquals(
                sharedCounter,
                1,
                "Shared counter was modified by another test"
        );
    }

    // 3. Order-dependent failure
    @Test(dependsOnMethods = "setupTest")
    public void orderDependentTest() {
        Assert.assertEquals(
                sharedCounter,
                1,
                "Setup test did not initialize the expected state"
        );
    }

    @Test
    public void setupTest() {
        sharedCounter = 1;
    }
}
