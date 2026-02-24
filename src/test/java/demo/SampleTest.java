package demo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest {

    @Test
    public void testAddition() {
        Assert.assertEquals(10 + 20, 30);
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(20 - 10, 10);
    }
}
