import java.util.LinkedHashMap;
import java.util.Map;

// Checkpoint B: Extract Parsing
class StudentInputParser {
    public ParsedStudent parse(String raw) {
        Map<String, String> kv = new LinkedHashMap<>();
        for (String p : raw.split(";")) {
            String[] t = p.split("=", 2);
            if (t.length == 2) kv.put(t[0].trim(), t[1].trim());
        }
        ParsedStudent ps = new ParsedStudent();
        ps.name = kv.getOrDefault("name", "");
        ps.email = kv.getOrDefault("email", "");
        ps.phone = kv.getOrDefault("phone", "");
        ps.program = kv.getOrDefault("program", "");
        return ps;
    }
}