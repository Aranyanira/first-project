package practice_12.TaskThree;

public class StudentGrade<T extends Number> {
    private String name;
    private T grade;
    private String subject;

    public StudentGrade(String name, T grade, String subject) {
        this.name = name;
        this.grade = grade;
        this.subject = subject;
    }

    public String getName() {
        return name;
    }

    public T getGrade() {
        return grade;
    }

    public String getSubject() {
        return subject;
    }
}
