package practice_12.TaskSix;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    TaskService taskService = new TaskService();
    Task<Integer> washDishes = new Task(1, "Запланировано", 3, LocalDate.now());
    Task<Integer> cleanTable = new Task(2, "Отменено", 1, LocalDate.MAX);
    Task<Integer> cookSoup = new Task(3, "Запланировано", 10, LocalDate.now());

    @Test
    @DisplayName("Добавление задачи в список")
    void addTask() {
        taskService.addTask(washDishes);
        assertEquals(List.of(washDishes), taskService.searchByStatus("Запланировано"));
    }

    @Test
    void removeTask() {
        taskService.addTask(washDishes);
        taskService.removeTask(washDishes);
        assertEquals(0, taskService.getTasks().size());
    }

    @Test
    void searchByStatus() {
        taskService.addTask(washDishes);
        taskService.addTask(cleanTable);
        taskService.addTask(cookSoup);

        taskService.searchByStatus("Отменено");
        assertTrue(taskService.getTasks().contains(cleanTable));
    }

    @Test
    void searchByPriority() {
        taskService.addTask(washDishes);
        taskService.addTask(cookSoup);

        taskService.searchByPriority(10);
        assertTrue(taskService.getTasks().contains(cookSoup));
    }

    @Test
    void sortByDate() {
        taskService.addTask(washDishes);
        taskService.addTask(cleanTable);
        taskService.addTask(cookSoup);

        assertEquals(washDishes, taskService.getTasks().get(0));
    }
}