package practice_12.TaskOne;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class EntityManager <T extends Entity> {
    private CopyOnWriteArrayList<T> entities = new CopyOnWriteArrayList<>();

    public void add(T entity) {
        entities.add(entity);
    }

    public void remove(T entity) {
        entities.remove(entity);
    }

    public List<T> getAll() {
        return List.copyOf(entities);
    }

    public List<T> filterByAge(int max, int min) {
        return entities.stream()
                .filter(entity -> entity.getAge() >= min && entity.getAge() <= max)
                .collect(Collectors.toList());
    }

    public List<T> filterByName(String name) {
        return entities.stream()
                .filter(entity -> entity.getName().equals(name))
                .collect(Collectors.toList());
    }

    public List<T> filterByStatus (boolean isActive) {
        return entities.stream()
                .filter(entity -> entity.isActive() == isActive)
                .collect(Collectors.toList());
    }
}
