package nl.noach05.semester4.ransomwaresurveybackend.service.exception;

public class UserIdAlreadyExistsException extends Exception{

    public UserIdAlreadyExistsException() {
        super("This employee id already exists in database!");
    }
}
