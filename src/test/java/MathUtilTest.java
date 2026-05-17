import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.demo01.MathUtil;

public class MathUtilTest {
    /**
     * @Test JUnit sẽ phối hợp với JVM để chạy hàm này.
     * @Test phía hậu trường chính là public static void main()
     * Có nhiều @Test ứng với nhiều case khác nhau để kiểm thử hàm tính giai thừa
     */
    // @Test
    // public void testGetFactorialGivenRightArgumentReturnsWell() {
    //     //--- Input
    //     int n = 0;

    //     //--- Expected & Actual
    //     long expected = 1;
    //     long actual = MathUtil.getFactorial(n);

    //     /**
    //      * So sánh EXPECTED vs. Actual
    //      */
    //     assertEquals(expected, actual);
    // }

    @Test
    public void testGetFactorialGivenWrongArgumentThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            MathUtil.getFactorial(21);
        });
    }
}
