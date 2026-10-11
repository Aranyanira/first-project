package practice_12.TaskFive;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {
    InventoryService inventoryService = new InventoryService();
    Product cheesecake = new Product("Чизкейк", 400.00, "Торты");
    Product prague = new Product("Прага", 200.00, "Торты");
    Product honeyCake = new Product("Медовик", 980.00, "Торты");
    Product schwarzwald = new Product("Шварцвальд", 1890.99, "Торты");
    Product toner = new Product("Тонер для лица", 400.99, "Косметика");
    Product mask = new Product("Маска для лица", 4460, "Косметика");

    @Test
    @DisplayName("Успешное добавление товара в список")
    public void addItemToInventory() {
        inventoryService.addItemToInventory(cheesecake);
        assertEquals(List.of(cheesecake), inventoryService.getItemsByCategory("Торты"));
    }

    @Test
    @DisplayName("Неуспешное добавление товара в список")
    public void addItemToInventoryNegative() {
        inventoryService.setInventoryOpen(false);
        assertThrows(RuntimeException.class, () -> inventoryService.addItemToInventory(cheesecake));
    }

    @Test
    @DisplayName("Проверка получения списка по категории")
    public void getItemsByCategoryTest () {
        inventoryService.addItemToInventory(cheesecake);
        inventoryService.addItemToInventory(prague);
        inventoryService.addItemToInventory(honeyCake);
        inventoryService.addItemToInventory(toner);

        List<Product> filteredList = inventoryService.getItemsByCategory("Косметика");
        assertEquals(List.of(toner), filteredList);
    }

    @Test
    @DisplayName("Проверка фильтрации по цене")
    public void getItemsByPriceTest () {
        inventoryService.addItemToInventory(cheesecake);
        inventoryService.addItemToInventory(prague);
        inventoryService.addItemToInventory(honeyCake);
        inventoryService.addItemToInventory(toner);
        inventoryService.addItemToInventory(mask);
        inventoryService.addItemToInventory(schwarzwald);

        assertEquals(2, inventoryService.filterByPrice(200, 400).size());
    }
}