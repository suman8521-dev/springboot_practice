package com.example.demo.services;

import org.springframework.stereotype.Service;
import java.util.UUID;

import static com.example.demo.constant.ApplicationConstant.EMPTY_STRING;
import static com.example.demo.constant.ApplicationConstant.HYPHEN;

@Service
public class UUIDGeneratorService {

    public String generateUUID(int count){
        String generateUUID=EMPTY_STRING;

        for (int i=0;i<count;i++){
            String uuid= UUID.randomUUID().toString().replace(HYPHEN,EMPTY_STRING);
            generateUUID=generateUUID.concat(uuid);
        }
        return generateUUID;
    }
    public String getUUID(){
   return generateUUID(2);
    }
}
