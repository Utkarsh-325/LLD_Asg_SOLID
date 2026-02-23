import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Checkpoint C: Extract Validation
class StudentValidator {
    public List<String> validate(ParsedStudent ps) {
        List<String> errors = new ArrayList<>();
        if (ps.name.isBlank()) errors.add("name is required");
        if (ps.email.isBlank() || !ps.email.contains("@")) errors.add("email is invalid");
        if (ps.phone.isBlank() || !ps.phone.chars().allMatch(Character::isDigit)) errors.add("phone is invalid");

        List<String> validPrograms = Arrays.asList("CSE", "AI", "SWE");
        if (!validPrograms.contains(ps.program)) errors.add("program is invalid");

        return errors;
    }
}