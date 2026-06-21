import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class OnlineOrderTest {

    private OnlineOrder onlineOrder;

    @BeforeAll
    static void initAll() {
        System.out.println("🔧 Запуск всех тестов для OnlineOrder.");
    }

    @BeforeEach
    void setUp() {
        onlineOrder = new OnlineOrder("Иван Петров");
        System.out.println("Создан новый онлайн заказ для Ивана Петрова");
    }

    @AfterEach
    void tearDown() {
        System.out.println("  🧹 Тест завершен. Очистка не требуется.");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("🏁 Все тесты OnlineOrder завершены.");
    }

    @Test
    @DisplayName("проверка добавления элемента")
    void testAddItem() {
        onlineOrder.addItem("Ноутбук");

        assertEquals(1, onlineOrder.getItemCount(), "После добавления одного товара размер списка должен быть равен 1");
    }

    @Test
    @DisplayName("проверка удаление элемента")
    void testRemoveItem() {
        onlineOrder.addItem("Телефон");
        onlineOrder.addItem("Чехол");

        boolean isRemoved = onlineOrder.removeItem("Телефон");
        boolean isNotRemoved = onlineOrder.removeItem("Книга");

        assertTrue(isRemoved, "Метод должен вернуть true при успешном удалении существующего товара");
        assertFalse(isNotRemoved, "Метод должен вернуть false, если товара нет в списке");
        assertEquals(1, onlineOrder.getItemCount(), "После удаления одного из двух товаров должен остаться 1 товар");
    }

    @Test
    @DisplayName("проверка на отметки доставлены")
    void testMarkDelivered() {
        assertFalse(onlineOrder.isDelivered(), "Новый заказ изначально не должен быть доставлен");

        onlineOrder.markDelivered();

        assertTrue(onlineOrder.isDelivered(), "После вызова markDelivered статус должен измениться на true");
    }

    @Test
    @DisplayName("проверка на получение размера элементов")
    void testGetItemCount() {
        assertEquals(0, onlineOrder.getItemCount(), "Изначально у нового заказа должно быть 0 элементов");

        onlineOrder.addItem("Мышка");
        onlineOrder.addItem("Клавиатура");

        assertEquals(2, onlineOrder.getItemCount(), "После добавления двух элементов счетчик должен вернуть 2");
    }

    @Test
    @DisplayName("проверка на доставку")
    void testIsDelivered() {
        assertFalse(onlineOrder.isDelivered(), "По умолчанию поле delivered должно быть false");
    }
}
