package com.example.demo.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    private String id;

    private TaskInfo task;
    private boolean done;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TaskInfo {
        private String taskName;
        private String priority;
        private String deadline;
    }
}