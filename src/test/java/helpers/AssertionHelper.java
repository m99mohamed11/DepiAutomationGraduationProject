package helpers;

import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AssertionHelper {

    public static <T extends Comparable<? super T>> void assertSorted(
            List<T> actual, boolean descending, String message) {
        List<T> expected = new ArrayList<>(actual);
        if (descending) {
            expected.sort(Collections.reverseOrder());
        } else {
            Collections.sort(expected);
        }
        Assert.assertEquals(actual, expected, message);
    }
}