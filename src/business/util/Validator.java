package business.util;

import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

/**
 * Central place for form validation and validation feedback.
 */
public final class Validator {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[A-Za-z]{2,}$");
    private static final Pattern NAME = Pattern.compile("^[A-Za-z][A-Za-z .'-]{1,49}$");
    private static final Pattern PHONE = Pattern.compile("^\\+?[0-9 ()-]{7,20}$");
    private static final Pattern USERNAME = Pattern.compile("^[A-Za-z][A-Za-z0-9._]{3,19}$");

    public static final int MIN_EMPLOYEE_AGE = 18;
    public static final int MAX_EMPLOYEE_AGE = 75;

    private Validator() {
    }

    public static boolean isNotBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }

    public static String requiredText(String value) {
        return isNotBlank(value) ? value.trim() : null;
    }

    public static void showValidationError(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.WARNING_MESSAGE);
    }

    public static LocalDate parseLocalDate(String value) {
        String text = requiredText(value);
        if (text == null) {
            return null;
        }
        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException exception) {
            return null;
        }
    }

    public static Integer parsePositiveInteger(String value) {
        String text = requiredText(value);
        if (text == null) {
            return null;
        }
        try {
            int parsedValue = Integer.parseInt(text);
            return parsedValue > 0 ? parsedValue : null;
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    public static Double parseNonNegativeDouble(String value) {
        String text = requiredText(value);
        if (text == null) {
            return null;
        }
        try {
            double parsedValue = Double.parseDouble(text);
            return Double.isFinite(parsedValue) && parsedValue >= 0 ? parsedValue : null;
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    public static boolean isValidEmail(String s) {
        return isNotBlank(s) && EMAIL.matcher(s.trim()).matches();
    }

    public static boolean isValidName(String s) {
        return isNotBlank(s) && NAME.matcher(s.trim()).matches();
    }

    public static boolean isValidPhone(String s) {
        return isNotBlank(s) && PHONE.matcher(s.trim()).matches();
    }

    public static boolean isValidEmployeeAge(int age) {
        return age >= MIN_EMPLOYEE_AGE && age <= MAX_EMPLOYEE_AGE;
    }

    /** Parses an age typed into a text field; returns -1 if it is not a number. */
    public static int parseAge(String s) {
        if (!isNotBlank(s)) {
            return -1;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /** 4-20 chars, starts with a letter, letters/digits/dot/underscore only. */
    public static boolean isValidUsername(String s) {
        return s != null && USERNAME.matcher(s).matches();
    }

    /** At least 8 chars, upper, lower, digit, special character, no spaces. */
    public static boolean isStrongPassword(String s) {
        if (s == null || s.length() < 8 || s.contains(" ")) {
            return false;
        }
        boolean upper = false, lower = false, digit = false, special = false;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                upper = true;
            } else if (Character.isLowerCase(c)) {
                lower = true;
            } else if (Character.isDigit(c)) {
                digit = true;
            } else {
                special = true;
            }
        }
        return upper && lower && digit && special;
    }

    /** Message to show under a password field when isStrongPassword fails. */
    public static String passwordRules() {
        return "Password must be at least 8 characters and include an uppercase letter, "
                + "a lowercase letter, a digit and a special character (no spaces).";
    }
}
