import java.util.List;

public class Fine {
    private String plateNumber;
    private List<Violation> violations;
    
    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public List<Violation> getViolations() {
        return violations;
    }
    public int getTotalFee(){
        int totalFee = 0;
        for (Violation violation : violations){
            totalFee += violation.getFee();
        }
        return totalFee;
    }

    public void printFineDetails(){
        System.out.println("Traffic fine for car: " + plateNumber);
        System.out.println("Total amount: " + getTotalFee()+ " EGP");
        System.out.println("Violations:");
        for (Violation violation : violations){
            System.out.println("- " + violation.getMessage() + " : " + violation.getFee() + " EGP");
        }
    }

}
