package edu.pitt.se;

public class PatientDataStrategy implements DataProcessingStrategy {
    @Override
    public String process(String input) {
        String result=input;

        //check for the required fields
        if(!result.contains("Name") || !result.contains("Condition")){
            return "Invalid patient record.";
        }
        //mask the name
        result =result.replaceAll("Name: [A-Za-z ]+", "Name: *****");

        return "[PATIENT] " +result;
    }
}
