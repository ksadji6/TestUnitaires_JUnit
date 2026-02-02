package net.esmtaql;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MethodSourceTest {
    @ParameterizedTest
    @MethodSource("argumentsProvider")
    void factorialTest(int number, int expected) {
        MathUtils mathUtils = new MathUtils();
        assertEquals(expected, mathUtils.factoriel(number));
    }

    static Stream<Arguments> argumentsProvider() {
        return Stream.of(
                Arguments.arguments(0, 1),
                Arguments.arguments(3, 6),
                Arguments.arguments(5, 120)
        );
    }
}
