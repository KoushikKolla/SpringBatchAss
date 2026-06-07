package com.example.springbatchdemo.writer;

import com.example.springbatchdemo.model.Employee;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
public class ConsoleWriter implements ItemWriter<Employee> {

    @Override
    public void write(Chunk<? extends Employee> chunk) {

        for (Employee employee : chunk) {
            System.out.println(employee);
        }
    }
}