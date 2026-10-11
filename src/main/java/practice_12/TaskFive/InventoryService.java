package practice_12.TaskFive;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class InventoryService {
    private Map<String, List<Product>> inventory = new ConcurrentHashMap<>();
    private volatile boolean isInventoryOpen = true;

    public void setInventoryOpen(boolean inventoryOpen) {
        isInventoryOpen = inventoryOpen;
    }

    public void addItemToInventory(Product product) {
        if (!isInventoryOpen) {
            throw new RuntimeException("Склад закрыт. Добавление товара невозможно.");
        }
        inventory.computeIfAbsent(product.getCategory(), category -> new CopyOnWriteArrayList<>()).add(product);
    }

    public List<Product> getItemsByCategory(String category) {
        List<Product> filteredList = inventory.getOrDefault(category, List.of());
        if (filteredList.isEmpty()) {
            throw new OutOfStockException("В категории не найдено товаров.");
        }
        return List.copyOf(filteredList);
    }

    public List<Product> filterByPrice(double min, double max) {
        List<Product> filteredList = inventory.values().stream()
                .flatMap(List::stream)
                .filter(product -> product.getPrice() >= min && product.getPrice() <= max)
                .toList();
        return List.copyOf(filteredList);
    }
}
