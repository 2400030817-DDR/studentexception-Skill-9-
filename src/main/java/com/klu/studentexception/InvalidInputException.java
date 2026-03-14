package com.klu.studentexception;

public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String msg){
        super(msg);
    }
}