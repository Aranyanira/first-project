package practice_12.TaskFour;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovieServiceTest {
    MovieService<Double> movieService = new MovieService();
    Movie hungerGames = new Movie("Голодные игры", 2012, "Нина Джейкобсон");
    Movie twilight = new Movie("Сумерки", 2010, "Кэтрин Хардвик");
    Rating hungerGamesRatingOne = new Rating(5);
    Rating hungerGamesRatingTwo = new Rating(10);
    Rating twilightRating = new Rating(7);
    Rating twilightAddRating = new Rating(8);
    Rating twilightAddSecondRating = new Rating(10);
    Rating twilightIncorrectRating = new Rating(100);
    @Test
    @DisplayName("Успешное добавление фильма в список")
    void addMoviePositiveTest() {
        movieService.addRating(twilight, twilightRating);
        movieService.addRating(twilight, twilightAddRating);
        movieService.addRating(twilight, twilightAddSecondRating);
        assertEquals(1, movieService.getRatings().size());
    }

    @Test
    @DisplayName("Добавление некорректной оценки к фильму")
    void addMovieNegativeTest() {
        assertThrows(IllegalArgumentException.class, () -> movieService.addRating(twilight, twilightIncorrectRating));
    }

    @Test
    @DisplayName("Расчет средней оценки по фильму")
    void calculateAverageRatingTest() {
        movieService.addRating(twilight, twilightRating);
        movieService.addRating(twilight, twilightAddSecondRating);

        double average = movieService.calculateAverageRating(twilight);
        double result = Math.round(average * 10.0) / 10.0;
        assertEquals(8.5, result);
    }

    @Test
    @DisplayName("Проверка сортировки фильмов по рейтингу")
    void sortMoviesByRatingTest() {
        movieService.addRating(twilight, twilightRating);
        movieService.addRating(twilight, twilightAddRating);
        movieService.addRating(twilight, twilightAddSecondRating);
        movieService.addRating(hungerGames, hungerGamesRatingOne);
        movieService.addRating(hungerGames, hungerGamesRatingTwo);

        Movie firstTitle = movieService.sortMoviesByRating().get(0);
        assertEquals(twilight, firstTitle);
    }
}