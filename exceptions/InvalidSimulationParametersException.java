package exceptions;
public class InvalidSimulationParametersException extends Exception{
    public InvalidSimulationParametersException(String message){
        super(message);
    }

    @Override 
    public String getMessage(){
        return super.getMessage();
    }
}