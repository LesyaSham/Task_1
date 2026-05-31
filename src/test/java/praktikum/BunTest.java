package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BunTest {

    private static Stream<Arguments> getBunTestData() {
        return  Stream.of(
                Arguments.of("black bun", 100.0f),
                Arguments.of("white bun", 150.5f),
                Arguments.of("red bun", 0.0f),
                Arguments.of("", -50.0f),
                Arguments.of(null, 999.99f)
        );
    }

    @ParameterizedTest
    @MethodSource("getBunTestData")
    public void getName_VariousTestData_ReturnsCorrectName(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName(), "Метод getName вернул некорректное имя булочки");
    }

    @ParameterizedTest
    @MethodSource("getBunTestData")
    public void getPrice_VariousTestData_ReturnsCorrectPrice(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(price, bun.getPrice(), 0.001f, "Метод getPrice вернул некорректную цену булочки");
    }
}