package test;

import junit.framework.Test;
import junit.framework.TestSuite;

public class AllTests {
    public static Test suite() {
        TestSuite suite = new TestSuite("Horse Stable Tests");
        suite.addTestSuite(HorseTest.class);
        suite.addTestSuite(StableTest.class);
        return suite;
    }
}
