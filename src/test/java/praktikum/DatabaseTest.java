package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DatabaseTest {

    private Database database;

    @BeforeEach
    public void setUp() {
        database = new Database();
    }

    @Test
    public void availableBuns_NoConditions_ReturnsThreeBuns() {
        List<Bun> buns = database.availableBuns();

        assertFalse(buns.isEmpty(), "Список булочек не должен быть пустым");
        assertEquals(3, buns.size(), "В базе данных должно быть ровно 3 булочки");
    }

    @Test
    public void availableIngredients_NoConditions_ReturnsSixIngredients() {
        List<Ingredient> ingredients = database.availableIngredients();

        assertFalse(ingredients.isEmpty(), "Список ингредиентов не должен быть пустым");
        assertEquals(6, ingredients.size(), "В базе данных должно быть ровно 6 ингредиентов");
    }
}