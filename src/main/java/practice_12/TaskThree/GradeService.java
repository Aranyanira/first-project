package practice_12.TaskThree;

import java.util.ArrayList;
import java.util.List;

public class GradeService<T extends Number>{
    private List<StudentGrade<T>> studentGradeList =  new ArrayList<>();

    public synchronized void addGrade(StudentGrade<T> studentGrade) {
        if(studentGrade.getGrade().doubleValue() < 0) {
            throw new InvalidGradeException("Оценка не может быть отрицательной.");
        }
        studentGradeList.add(studentGrade);
    }

    public double calculateAverageBySubject(String subject) {
        return studentGradeList.stream()
                .filter(student -> student.getSubject().equals(subject))
                .mapToDouble(grade -> grade.getGrade().doubleValue())
                .average()
                .orElse(0.0);
    }

    public List<StudentGrade<T>> getStudentGradeList() {
        return studentGradeList;
    }
}
