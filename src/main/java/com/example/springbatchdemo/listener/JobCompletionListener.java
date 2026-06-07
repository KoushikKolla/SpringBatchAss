package com.example.springbatchdemo.listener;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.StepExecution;
import org.springframework.stereotype.Component;

@Component
public class JobCompletionListener
        implements JobExecutionListener {

    @Override
    public void afterJob(JobExecution jobExecution) {

        StepExecution stepExecution =
                jobExecution.getStepExecutions()
                        .iterator()
                        .next();

        System.out.println(
                "Read Count : "
                        + stepExecution.getReadCount());

        System.out.println(
                "Write Count : "
                        + stepExecution.getWriteCount());
    }
}