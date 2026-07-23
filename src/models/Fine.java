package models;

import java.util.List;

public class Fine 
{
    private String plateNumber;
    private List<Violation> violations;
    private double total;
    
    public Fine(String plateNumber, List<Violation> violations) 
    {
        this.plateNumber = plateNumber;
        this.violations = violations;
        this.total = calculateTotal(violations);
    }

    public String getPlateNumber()
    {
        return plateNumber;
    }

    public List<Violation> getViolations()
    {
        return violations;
    }

    public double getTotal()
    {
        return total;
    }

    private double calculateTotal(List<Violation> violations)
    {
        if(violations == null || violations.isEmpty())
            return 0;

        double subtotal = 0;
        for(Violation v : violations)
            subtotal += v.getFee();

        return subtotal;
    }

    public void print()
    {
        System.out.println("Traffic fine for car " + plateNumber);
        System.out.println("Total amount: " + total + " EGP");
        
        System.out.println("Violations:");
        for(Violation v : violations)
            System.out.println("- " + v.getDescription() + " : " + v.getFee() + " EGP");
    }
}
