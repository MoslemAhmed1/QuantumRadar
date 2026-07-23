package rules;

import models.*;

public class SeatBeltRule implements Rule
{
    private double fee;

    public SeatBeltRule(double fee) 
    {
        this.fee = fee;
    }

    @Override
    public String getName() { return "Seatbelt"; }

    @Override
    public Violation check(Observation observation)
    {
        if(observation.isSeatbeltFastened()) return null;

        return new Violation("Seatbelt not fastened", fee);
    }    
}
