package org.example.sona.exception;

public class InvalidUserProfile extends  RuntimeException{
    public InvalidUserProfile(String message)
    {
        super(message);
    }

}
