package mock_training.live_coding;

/*
Создать класс Person с полями name и age, геттерами/сеттерами и методом print().
 */
public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new NullPointerException("Name can't be null or empty");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age == 0) {
            throw new IllegalArgumentException("Age can't be 0");
        }
        this.age = age;
    }

    public void print() {
        System.out.println("age: " + this.age + ", name: " + this.name);
    }

    /*
    Создать метод isAdult в классе Person, возвращающий true, если возраст ≥ 18.
     */

    public boolean isAdult() {
        return this.age >= 18;
    }

}
