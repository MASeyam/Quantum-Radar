import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuantumRadar {
    private List<TrafficRule> rules;
    private List<Fine> fines;
    private Map<String, Integer> violationCounts;


public QuantumRadar(List<TrafficRule> rules) {
    this.rules = rules;
    this.fines = new ArrayList<>();
    this.violationCounts = new HashMap<>();
}   

    public void processObservation(Observation observation) {
    List<Violation> violations = new ArrayList<>();

    for (TrafficRule rule : rules) {
        Violation violation = rule.check(observation);

        if (violation != null) {
            violations.add(violation);

            String ruleName = violation.getRuleName();
            int currentCount = violationCounts.getOrDefault(ruleName, 0);
            violationCounts.put(ruleName, currentCount + 1);
        }
    }

    if (!violations.isEmpty()) {
        Fine fine = new Fine(observation.getPlateNumber(), violations);
        fines.add(fine);
    }
}

    public List<Fine> getAllPossibleFines() {
        return fines;
    }

    public Map<String, Integer> getViolationCounts() {
        return violationCounts;
    }

}
