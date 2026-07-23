public class SpeedLimitRule implements TrafficRule {
    private VehicleType vehicleType;
    private int maxAllowedSpeed;
    private int fineFee;

    public SpeedLimitRule(VehicleType vehicleType, int maxAllowedSpeed, int fineFee) {
        this.vehicleType = vehicleType;
        this.maxAllowedSpeed = maxAllowedSpeed;
        this.fineFee = fineFee;
    }

    @Override
    public Violation check(Observation observation) {
        if (observation.getVehicleType() == vehicleType && observation.getSpeed() > maxAllowedSpeed) {
            String message = "speed of " + observation.getSpeed() + " exceeded max allowed "+ maxAllowedSpeed;
            return new Violation("SpeedLimitRule", message, fineFee);
        }

        return null;
    }
}


