import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import com.example.demo01.MathUtil;

public class MathUtilDDTTest {
    public static Stream<Arguments> initData() {
        return Stream.of(
            Arguments.of(0, 1L),
            Arguments.of(1, 1L),
            Arguments.of(2, 2L),
            Arguments.of(3, 6L),
            Arguments.of(4, 24L),
            Arguments.of(5, 120L),
            Arguments.of(6, 720L)
        );
    }

    @ParameterizedTest
    @MethodSource("initData")
    void testFactorial(int input, Long expected) {
        assertEquals(expected, MathUtil.getFactorial(input));
    }

}
