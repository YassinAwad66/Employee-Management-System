package validation;

import exception.ValidationException;
import model.EmployeeFactory;
import service.DepartmentManager;

public final class Validator {

    private Validator() {
    }

    public static String requireNotEmpty(String value, String fieldName) throws ValidationException {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(fieldName + " is required.");
        }
        if (value.contains(",")) {
            throw new ValidationException(fieldName + " must not contain a comma.");
        }
        return value.trim();
    }

    // Use for employee and department names
    public static String requireName(String value, String fieldName) throws ValidationException {
        String name = requireNotEmpty(value, fieldName);

        for (char c : name.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ') {
                throw new ValidationException(fieldName + " must contain letters only.");
            }
        }
        return name;
    }

    public static int parseId(String text) throws ValidationException {
        try {
            int id = Integer.parseInt(requireNotEmpty(text, "ID"));
            if (id <= 0) {
                throw new ValidationException("ID must be greater than zero.");
            }
            return id;
        } catch (NumberFormatException e) {
            throw new ValidationException("ID must be a whole number.");
        }
    }

    public static int parseAge(String text) throws ValidationException {
        try {
            int age = Integer.parseInt(requireNotEmpty(text, "Age"));
            if (age < 18 || age > 65) {
                throw new ValidationException("Age must be between 18 and 65.");
            }
            return age;
        } catch (NumberFormatException e) {
            throw new ValidationException("Age must be a whole number.");
        }
    }

    public static double parseNonNegativeDouble(String text, String fieldName) throws ValidationException {
        try {
            double number = Double.parseDouble(requireNotEmpty(text, fieldName));
            if (!Double.isFinite(number) || number < 0) {
                throw new ValidationException(fieldName + " must be zero or more.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new ValidationException(fieldName + " must be a number.");
        }
    }

    public static String requireSupportedType(String type) throws ValidationException {
        if (type == null || !EmployeeFactory.isSupported(type)) {
            throw new ValidationException("Unsupported employee type: " + type);
        }
        return type;
    }

    public static String requireValidDepartment(String name, DepartmentManager dm)
            throws ValidationException {
        String clean = requireNotEmpty(name, "Department");
        if (!dm.nameExists(clean)) {
            throw new ValidationException("Please select a valid department.");
        }
        return clean;
    }
}