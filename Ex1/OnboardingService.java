import java.util.List;

public class OnboardingService {
    private final StudentRepository repository;
    private final StudentInputParser parser;
    private final StudentValidator validator;
    private final OnboardingPresenter presenter;

    public OnboardingService(StudentRepository repository, OnboardingPresenter presenter) {
        this.repository = repository;
        this.presenter = presenter;
        this.parser = new StudentInputParser();
        this.validator = new StudentValidator();
    }

    public void registerFromRawInput(String raw) {
        presenter.showInput(raw);

        // Parsing
        ParsedStudent data = parser.parse(raw);

        // Validation
        List<String> errors = validator.validate(data);
        if (!errors.isEmpty()) {
            presenter.showValidationErrors(errors);
            return;
        }

        // Processing
        String id = IdUtil.nextStudentId(repository.count());
        StudentRecord student = new StudentRecord(id, data.name, data.email, data.phone, data.program);

        repository.save(student);

        // Presentation
        presenter.showRegistrationSuccess(student, repository.count());
        presenter.showDatabaseDump(repository.all());
    }
}