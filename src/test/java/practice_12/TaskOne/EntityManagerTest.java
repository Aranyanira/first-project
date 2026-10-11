package practice_12.TaskOne;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EntityManagerTest {
    EntityManager<Student> studentList = new EntityManager<>();
    @Test
    void addEntityToListPositiveCase() {
        Student student = new Student("Василиса", 23, true);
        studentList.add(student);
        assertAll(
                () -> assertEquals(1, studentList.getAll().size()),
                () ->assertTrue(studentList.getAll().contains(student))
        );
    }

    @Test
    void getEntityByStatusPositiveCase() {
        Student vasilisa = new Student("Василиса", 23, true);
        Student egor = new Student("Егор", 23, false);
        Student nikita = new Student("Никита", 23, true);

        studentList.add(vasilisa);
        studentList.add(egor);
        studentList.add(nikita);
        List<Student> students = studentList.filterByStatus(false);
        assertTrue(students.size() == 1);
    }
}