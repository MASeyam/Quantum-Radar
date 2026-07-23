import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<TrafficRule> rules = new ArrayList<>();

        rules.add(new SeatbeltRule());
        rules.add(new SpeedLimitRule(VehicleType.TRUCK, 60, 300));
        rules.add(new SpeedLimitRule(VehicleType.PRIVATE, 80, 300));

        QuantumRadar radar = new QuantumRadar(rules);

        LocalDateTime date = LocalDateTime.now(ZoneId.of("Africa/Cairo"));

        Observation privateCar = new Observation(
                "ABC1234", date, VehicleType.PRIVATE, 94, false);

        radar.processObservation(privateCar);

        for (Fine fine : radar.getAllPossibleFines()) {
            fine.printFineDetails();
        }

        System.out.println("Violated rules count:");

        for (Map.Entry<String, Integer> entry : radar.getViolationCounts().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
