package rules;

import models.*;

public interface Rule 
{
    String getName();
    Violation check(Observation observation);    
}
