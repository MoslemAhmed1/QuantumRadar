package models;

import java.time.LocalDate;

public class Observation 
{
    private String plateNumber;
    private LocalDate date;
    private CarType carType;
    private double speed;
    private boolean seatbeltFastened;

    public Observation(String plateNumber, LocalDate date, CarType carType, double speed, boolean seatbeltFastened) 
    {
        if (plateNumber == null || plateNumber.isBlank())
            throw new IllegalArgumentException("Plate number is required");
        if (carType == null)
            throw new IllegalArgumentException("Car type is required");
        if (speed < 0)
            throw new IllegalArgumentException("Speed cannot be negative");
        
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
    }

    public String getPlateNumber() { return plateNumber; }

    public LocalDate getDate() { return date; }

    public CarType getCarType() { return carType; }
    
    public double getSpeed() { return speed; }
    
    public boolean isSeatbeltFastened() { return seatbeltFastened; }
}
