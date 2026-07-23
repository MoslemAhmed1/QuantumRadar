import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import models.*;
import rules.*;

public class App {
    public static void main(String[] args) throws Exception 
    {
        List<Rule> rules = new ArrayList<>();
        rules.add(new SpeedLimitRule(CarType.TRUCK, 60, 300));
        rules.add(new SpeedLimitRule(CarType.PRIVATE, 80, 300));
        rules.add(new SeatBeltRule(100));

        Radar radar = new Radar(rules);

        List<Observation> observations = new ArrayList<>(); // Observations from physical radar
        observations.add(new Observation("ABC1234", LocalDate.of(2026, 7, 23), CarType.PRIVATE, 94, false));
        observations.add(new Observation("DEF5678", LocalDate.of(2026, 7, 23), CarType.TRUCK, 55, true));
        observations.add(new Observation("GHI9123", LocalDate.of(2026, 7, 24), CarType.TRUCK, 75, true));
        observations.add(new Observation("JKL4567", LocalDate.of(2026, 7, 25), CarType.BUS, 40, false));
        observations.add(new Observation("MNO8912", LocalDate.of(2026, 8, 26), CarType.PRIVATE, 85, true));

        for(Observation observation : observations)
        {
            Fine fine = radar.processObservation(observation);
            if(fine != null)
            {
                fine.print();
                System.out.println();
            }
        }

        System.out.println("All fines by plate:");
        for(Map.Entry<String, Double> entry : radar.getFinesByPlate().entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " EGP");
        }

        System.out.println();
        System.out.println("Violated rules count:");
        for(Map.Entry<String, Integer> entry : radar.getViolatedRulesCount().entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
