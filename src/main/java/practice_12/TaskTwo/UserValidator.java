package practice_12.TaskTwo;

import javax.xml.validation.Validator;

public class UserValidator {
    static boolean validationEnabled = true;

    public void nameValidator(String name) {
        if (!name.isEmpty() && name.startsWith(Character.toString(Character.toUpperCase(name.charAt(0))))) {
            System.out.println("Валидация имени прошла успешно");
        } else {
            throw new InvalidUserException("Имя должно быть не пустым и начинаться с заглавной буквы.");
        }
    }

    public void ageValidator(int age) {
        if (age >= 18 && age <=100) {
            System.out.println("Валидация возраста прошла успешно");
        } else {
            throw new InvalidUserException("Возраст должен быть в пределах от 18 до 100 лет.");
        }
    }

    public void emailValidator(String email) {
        if (!email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$")) {
            throw new InvalidUserException("Email должен соответствовать стандартному формату электронной почты.");
        } else System.out.println("Валидация email прошла успешно");;
    }

    public void validateAll(User user) {
        if (validationEnabled) {
            nameValidator(user.getName());
            ageValidator(user.getAge());
            emailValidator(user.getEmail());
        }
    }
}
