package com.example.springbootcurd.exception;

public class ResourceNotFoundException  extends  RuntimeException{
    public  ResourceNotFoundException(String msg){
        super(msg);
    }
}
