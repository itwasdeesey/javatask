class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

class WeakPasswordException extends Exception {
    public WeakPasswordException(String message) {
        super(message);
    }
}

class UserRegistrationService {

    public void registerUser(String email, String password) throws InvalidEmailException, WeakPasswordException {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new InvalidEmailException("Email має бути дійсним.");
        }

        if (password.length() < 8) {
            throw new WeakPasswordException("Пароль має містити не менше 8 символів.");
        }

        System.out.println("Користувач успішно зареєстрований!");
    }
}

public class Main {
    public static void main(String[] args) {
        UserRegistrationService registrationService = new UserRegistrationService();

        try {
            String email = "user@domain.com";
            String password = "password123";

            registrationService.registerUser(email, password);
        } catch (InvalidEmailException e) {
            System.out.println("Помилка реєстрації: " + e.getMessage());
        } catch (WeakPasswordException e) {
            System.out.println("Помилка реєстрації: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Сталася невідома помилка: " + e.getMessage());
        }
    }
}
