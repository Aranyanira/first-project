package practice_12.TaskSix;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class TaskService <T> {

    private List<Task<T>> tasks = new ArrayList<>();

    public synchronized void addTask (Task<T> t){
        boolean isExistedTask = tasks.stream()
                        .anyMatch(task -> Objects.equals(task.getID(), t.getID()));
        if(!isExistedTask){
            tasks.add(t);
        }
    }

    public synchronized void removeTask (Task<T> t){
        tasks.removeIf(task -> Objects.equals(task.getID(), t.getID()));
    }

    public synchronized List<Task<T>> searchByStatus(String status) {
        List<Task<T>> result = tasks.stream()
                .filter(t -> t.getStatus().equals(status))
                .toList();
        return List.copyOf(result);
    }

    public synchronized List<Task<T>> searchByPriority(int priority) {
        List<Task<T>> result = tasks.stream()
                .filter(t -> t.getPriority() == priority)
                .toList();
        return List.copyOf(result);
    }

    public synchronized List<Task<T>> sortByDate (String date) {
        List<Task<T>> result = tasks.stream()
                .sorted(Comparator.comparing(Task::getDate))
                .toList();
        return List.copyOf(result);
    }

    public List<Task<T>> getTasks() {
        return tasks;
    }
}
