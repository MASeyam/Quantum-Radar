public class Violation {
    private String ruleName;
    private String message;
    private int fee;

    public Violation(String ruleName, String message, int fee) {
        this.ruleName = ruleName;
        this.message = message;
        this.fee = fee;
    }

    public String getRuleName() {
        return ruleName;
    }

    public String getMessage() {
        return message;
    }

    public int getFee() {
        return fee;
    }
}
