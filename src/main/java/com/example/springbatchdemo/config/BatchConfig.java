package com.example.springbatchdemo.config;

import com.example.springbatchdemo.model.Employee;
import com.example.springbatchdemo.writer.ConsoleWriter;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {
//////////ASSIGNMENT-1
/// READER
    @Bean
    public FlatFileItemReader<Employee> reader() {
        return new FlatFileItemReaderBuilder<Employee>()
                .name("employeeReader")
                .resource(new ClassPathResource("employees.csv"))
                .delimited()
                .names("id","name","department")
                .targetType(Employee.class)
                .linesToSkip(1)
                .build();
    }
// WRITER IS IN WRITER PACKAGE BECAUSE IT IS CUSTOMIZED WRITER
    // EMPLOYEE STEP WITH CHUNK SIZE 2
    @Bean
    public Step employeeStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            ConsoleWriter writer) {

        return new StepBuilder(
                "employeeStep",
                jobRepository)
                .<Employee,Employee>chunk(
                        2,
                        transactionManager)
                .reader(reader())
                .writer(writer)
                .build();
    }
    //EMPLOYEE JOB
    @Bean
    public Job employeeJob(
            JobRepository jobRepository,
            Step employeeStep) {

        return new JobBuilder(
                "employeeJob",
                jobRepository)
                .start(employeeStep)
                .build();
    }
}

