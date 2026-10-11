package practice_12.TaskThree;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeServiceTest {
    StudentGrade mathGrade = new StudentGrade<>("Илья", 30, "Математика");
    StudentGrade mathGradeSecond = new StudentGrade<>("Никита", 100, "Математика");
    StudentGrade mathGradeThird = new StudentGrade<>("Елизавета", 1, "Математика");
    StudentGrade russianGrade = new StudentGrade<>("Алла", -1, "Русский язык");
    GradeService gradeList = new GradeService();

    @Test
    @DisplayName("Тест успешного добавления оценки в список оценок")
    void addGradePositiveTest() {
        gradeList.addGrade(mathGrade);
        assertEquals(1, gradeList.getStudentGradeList().size());
    }

    @Test
    @DisplayName("Попытка добавления отрицательной оценки в список")
    void addGradeNegativeTest() {
        assertThrows(InvalidGradeException.class, () -> gradeList.addGrade(russianGrade));
    }

    @Test
    @DisplayName("Успешный расчет средней оценки по категории")
    void calculateAveragePositiveTest() {
        gradeList.addGrade(mathGrade);
        gradeList.addGrade(mathGradeSecond);
        gradeList.addGrade(mathGradeThird);
        double average = gradeList.calculateAverageBySubject("Математика");
        double result = Math.round(average * 10.0) / 10.0;
        assertEquals(43.7, result);
    }
}