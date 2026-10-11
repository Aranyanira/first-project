package practice_12.TaskFour;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MovieService <T extends Number> {
    private ConcurrentHashMap<Movie, List<Rating>> ratings = new ConcurrentHashMap<>();

    public ConcurrentHashMap<Movie, List<Rating>> getRatings() {
        return ratings;
    }

    public void addRating(Movie movie, Rating<T> rating) {
        T value = rating.getRating();
        if (value == null || value.doubleValue() < 0 || value.doubleValue() > 10) {
            throw new IllegalArgumentException("Введите оценку от 1 до 10");
        }
        ratings.computeIfAbsent(movie, m -> new CopyOnWriteArrayList<>()).add(rating);
    }

    public double calculateAverageRating (Movie movie) {
        return ratings.getOrDefault(movie, List.of())
                .stream()
                .mapToDouble(m -> m.getRating().doubleValue())
                .average()
                .orElse(0.0);
    }

    public List<Movie> sortMoviesByRating() {
        return ratings.keySet()
                .stream()
                .sorted(Comparator.comparingDouble(this::calculateAverageRating).reversed())
                .toList();
    }
}
