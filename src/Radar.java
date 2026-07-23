import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import models.*;
import rules.*;

public class Radar 
{
    private List<Rule> rules;
    private List<Fine> fines = new ArrayList<>();
    private Map<String, Double> finesByPlate = new HashMap<>();
    private Map<String, Integer> violatedRulesCount = new HashMap<>();
    
    public Radar(List<Rule> rules) 
    {
        this.rules = rules;
    }

    public Fine processObservation(Observation observation)
    {
        List<Violation> violations = new ArrayList<>();

        for(Rule rule : rules)
        {
            Violation violation = rule.check(observation);
            if(violation != null)
            {
                violations.add(violation);
                int count = violatedRulesCount.getOrDefault(rule.getName(), 0);
                violatedRulesCount.put(rule.getName(), count + 1);
            }
        }

        if(violations.isEmpty())
            return null;

        Fine fine = new Fine(observation.getPlateNumber(), violations);
        fines.add(fine);

        double currentTotal = finesByPlate.getOrDefault(observation.getPlateNumber(), 0.0);
        finesByPlate.put(observation.getPlateNumber(), currentTotal + fine.getTotal());

        return fine;
    }

    public List<Fine> getAllFines()
    {
        return fines;
    }

    public Map<String, Double> getFinesByPlate()
    {
        return finesByPlate;
    }

    public Map<String, Integer> getViolatedRulesCount()
    {
        return violatedRulesCount;
    }
}
