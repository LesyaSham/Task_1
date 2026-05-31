package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredientTest {

    private static Stream<Arguments> getIngredientTestData() {
        return Stream.of(
                Arguments.of(IngredientType.SAUCE, "chili sauce", 300f),
                Arguments.of(IngredientType.FILLING, "cutlet", 100.5f),
                Arguments.of(IngredientType.SAUCE, "sour cream", 0.0f)
                );
    }

    @ParameterizedTest
    @MethodSource("getIngredientTestData")
    void getPrice_VariousTestData_ReturnsCorrectPrice(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals(price, ingredient.getPrice(), 0.001f, "Метод getPrice вернул некорректную цену ингредиента");
    }


    @ParameterizedTest
    @MethodSource("getIngredientTestData")
    public void getName_VariousTestData_ReturnsCorrectName(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals(name, ingredient.getName(), "Метод getName вернул некорректное имя ингредиента");
    }

    @ParameterizedTest
    @MethodSource("getIngredientTestData")
    public void getType_VariousTestData_ReturnsCorrectType(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals(type, ingredient.getType(), "Метод getType вернул некорректный тип ингредиента");
    }
}