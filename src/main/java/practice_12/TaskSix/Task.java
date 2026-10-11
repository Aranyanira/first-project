package practice_12.TaskSix;

import java.time.LocalDate;

public class Task <T> {
    //ID, статуса, приоритета и даты
    private T ID;
    private String status;
    private int priority;
    private LocalDate date;

    public Task(T ID, String status, int priority, LocalDate date) {
        this.ID = ID;
        this.status = status;
        this.priority = priority;
        this.date = date;
    }

    public T getID() {
        return ID;
    }

    public String getStatus() {
        return status;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDate getDate() {
        return date;
    }
}
