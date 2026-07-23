package rules;

import models.*;

public class SpeedLimitRule implements Rule
{
    private CarType carType;
    private double maxSpeed;
    private double fee;

    public SpeedLimitRule(CarType carType, double maxSpeed, double fee) 
    {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public String getName()
    {
        return carType + " speed limit";
    }

    @Override
    public Violation check(Observation observation)
    {
        if(observation.getCarType() != carType) return null;
        if(observation.getSpeed() <= maxSpeed) return null;

        String description = "speed of " + observation.getSpeed() + " exceeded max allowed " + maxSpeed;

        return new Violation(description, fee);
    }
}
