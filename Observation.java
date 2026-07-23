import java.time.LocalDateTime;


public class Observation {
    private String plateNumber;
    private LocalDateTime timestamp;
    private VehicleType vehicleType;
    private int speed;
    private boolean seatbeltFastened;

    // constructor
    public Observation(String plateNumber, LocalDateTime timestamp, VehicleType vehicleType, int speed,
            boolean seatbeltFastened) {
        this.plateNumber = plateNumber;
        this.timestamp = timestamp;
        this.vehicleType = vehicleType;
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return seatbeltFastened;
    }
}