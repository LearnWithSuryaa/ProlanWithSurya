package debug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import com.build.MinFinder; 

public class MinFinderTest {

    @Test
    public void testFindMin_PositiveNumbers() {
        assertEquals(1, MinFinder.findMin(1, 2, 3));
    }

    @Test
    public void testFindMin_NegativeNumbers() {
        assertEquals(-3, MinFinder.findMin(-1, -2, -3));
    }

    @Test
    public void testFindMin_ZeroAndPositive() {
        assertEquals(0, MinFinder.findMin(0, 0, 1));
    }
}
