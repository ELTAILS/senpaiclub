package com.senpaiclub.senpaiclub.exceptions;

public class EventNotFoundException extends RuntimeException{
    public EventNotFoundException()
    {
        super("Evento não encotrado");
    }

    public EventNotFoundException(String message)
    {
        super(message);
    }
}
