import java.util.List;

public class OnboardingPresenter {
    public void showInput(String raw) {
        System.out.println("INPUT: " + raw);
    }

    public void showRegistrationSuccess(StudentRecord record, int totalCount) {
        System.out.println("OK: created student " + record.getId());
        System.out.println("Saved. Total students: " + totalCount);
        System.out.println("CONFIRMATION:");
        System.out.println(record);
    }

    public void showValidationErrors(List<String> errors) {
        System.out.println("ERROR: cannot register");
        for (String error : errors) {
            System.out.println("- " + error);
        }
    }

    public void showDatabaseDump(List<StudentRecord> records) {
        System.out.println("\n-- DB DUMP --");
        System.out.println("| ID              | NAME | PROGRAM |");
        for (StudentRecord r : records) {
            // Matching the exact spacing from the sample output
            System.out.printf("| %-15s | %-4s | %-7s |%n",
                    r.getId(), r.getName(), r.getProgram());
        }
    }
}