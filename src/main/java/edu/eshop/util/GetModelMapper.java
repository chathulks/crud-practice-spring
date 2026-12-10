package edu.eshop.util;

import org.modelmapper.ModelMapper;

public class GetModelMapper {

    private static ModelMapper instance;

    private ModelMapper modelMapper;

    private GetModelMapper(){
        this.modelMapper = new ModelMapper();
    }

    public ModelMapper getModelMapper(){
        return modelMapper;
    }

    public static ModelMapper getInstance(){

//        if(instance == null){
//           return instance = new ModelMapper();
//        }
//        return instance;

        return instance == null ? instance = new ModelMapper() : instance;
    }

}
