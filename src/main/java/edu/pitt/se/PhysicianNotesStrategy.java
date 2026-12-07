package edu.pitt.se;

public class PhysicianNotesStrategy implements DataProcessingStrategy {
    @Override
    public String process(String input){
        String result = input;
        //remove filler words
        result= result.replace(" uhm","");
        result= result.replace(" basically", "");
        //spell out abbreviations
        result=result.replace("pt", "patient");
        result=result.replace("bp", "blood pressure");
        return "[NOTES] " +result;
    }
}
