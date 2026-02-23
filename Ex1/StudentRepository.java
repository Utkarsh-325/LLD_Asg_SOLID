import java.util.List;

// Checkpoint D: Decouple persistence
interface StudentRepository {
    void save(StudentRecord record);
    int count();
    List<StudentRecord> all();
}