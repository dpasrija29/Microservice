package com.abhishkT.blogrestapi.exception;


import lombok.Data;

import java.util.PrimitiveIterator;
@Data
public class ResourceNotFoundException extends  RuntimeException{
    private  String resourceName;

    private  String filedName;

    private  Long filedValue;

    public  ResourceNotFoundException(String resourceName,String filedName, Long filedValue){

        super(String.format("%s not found %s : '%s'",resourceName,filedName,filedValue));

        this.resourceName=resourceName;
        this.filedName=filedName;
        this.filedValue=filedValue;
    }

}
