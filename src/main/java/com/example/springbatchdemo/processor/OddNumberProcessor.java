package com.example.springbatchdemo.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

//PROCESS THE ODD NUMBER TO WRITER
@Component
public class OddNumberProcessor implements ItemProcessor<Integer,Integer> {

    @Override
    public Integer process(Integer item){
        if(item%2==0){
            return null;
        }
        return item;
    }
}
