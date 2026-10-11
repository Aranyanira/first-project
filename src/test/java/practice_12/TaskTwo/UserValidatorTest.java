package practice_12.TaskTwo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {
    UserValidator userValidator = new UserValidator();
    @Test
    void validateUserNamePositiveCase() {
        User user = new User("Анна", "test@mail.com", 19);
        assertDoesNotThrow(() -> userValidator.nameValidator(user.getName()));
    }

    @Test
    void validateUserNameNegativeCase() {
        User user = new User("анна", "test@mail.com", 19);
        assertThrows(InvalidUserException.class, () -> userValidator.nameValidator(user.getName()));
    }

    @Test
    void validateAllWithFeatureFlagTrue() {
        UserValidator.validationEnabled = true;
        User user = new User("анна", "testmail.com", 17);
        assertAll(
                () -> assertThrows(InvalidUserException.class, () -> userValidator.nameValidator(user.getName())),
                () -> assertThrows(InvalidUserException.class, () -> userValidator.ageValidator(user.getAge())),
                () -> assertThrows(InvalidUserException.class, () -> userValidator.emailValidator(user.getEmail()))
        );
    }
}