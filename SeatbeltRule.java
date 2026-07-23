public class SeatbeltRule  implements TrafficRule {
    private static final String RULE_NAME = "Seatbelt Rule";
    private static final String MESSAGE = "Seatbelt not fastned";
    private static final int FEE = 100;

    @Override
    public Violation check(Observation observation) {
        if (!observation.isSeatbeltFastened()) {
            return new Violation(RULE_NAME, MESSAGE, FEE);
        }
        return null;
    }
    
}
