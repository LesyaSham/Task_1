package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class BurgerTest {

    private Burger burger;

    @Mock
    Bun bunMock;

    @Mock
    Ingredient ingredientMock1;

    @Mock
    Ingredient ingredientMock2;

    @BeforeEach
    public void setUp() {
        burger = new Burger();
    }

    @Test
    void setBuns_ValidBun_BunIsSet() {
        burger.setBuns(bunMock);
        assertEquals(bunMock, burger.bun, "Булочка должна успешно установиться в бургер");
    }

    @Test
    void addIngredient_OneIngredient_IngredientIsAdded() {
        burger.addIngredient(ingredientMock1);

        assertEquals(1,burger.ingredients.size(), "Размер списка ингредиентов должен быть равен 1");
        assertTrue(burger.ingredients.contains(ingredientMock1), "Добавленный ингредиент должен быть в списке");
    }

    @Test
    void removeIngredient_IndexZeroWithOneIngredient_IngredientsListIsEmpty() {
        burger.addIngredient(ingredientMock1);
        burger.removeIngredient(0);

        assertTrue(burger.ingredients.isEmpty(), "Список ингредиентов должен стать пустым после удаления");
    }

    @Test
    void moveIngredient_IndexZeroToNewIndexOne_IngredientsAreSwapped() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        burger.moveIngredient(0, 1);

        assertEquals(ingredientMock2, burger.ingredients.get(0), "Второй ингредиент должен стать первым");
        assertEquals(ingredientMock1, burger.ingredients.get(1), "Первый ингредиент должен стать вторым");
    }

    @Test
    void getPrice_BunAndTwoIngredientsWithPrices_ReturnsCorrectTotalPrice() {
        Mockito.when(bunMock.getPrice()).thenReturn(100f);
        Mockito.when(ingredientMock1.getPrice()).thenReturn(200f);
        Mockito.when(ingredientMock2.getPrice()).thenReturn(300f);

        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        float expectedPrice = 700f;
        float actualPrice = burger.getPrice();

        assertEquals(expectedPrice, actualPrice,  0.001f, "Цена бургера рассчитана неверно");
    }

    @Test
    void getReceipt_BunAndIngredientWithAllData_ReturnsFormattedReceiptString() {
        Mockito.when(bunMock.getName()).thenReturn("black bun");
        Mockito.when(bunMock.getPrice()).thenReturn(100f);

        Mockito.when(ingredientMock1.getName()).thenReturn("dinosaur");
        Mockito.when(ingredientMock1.getPrice()).thenReturn(200f);
        Mockito.when(ingredientMock1.getType()).thenReturn(IngredientType.FILLING);

        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("black bun"));
        assertTrue(receipt.contains("dinosaur"));
        assertTrue(receipt.contains("Price: 400"));
    }
}