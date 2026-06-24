package com.gym.crm.storage;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class Storage {
    private final Map<Long, Object> traineeStorage = new HashMap<>();
    private final Map<Long, Object> trainerStorage = new HashMap<>();
    private final Map<Long, Object> trainingStorage = new HashMap<>();

    public Map<Long, Object> getTraineeStorage() {
        return traineeStorage;
    }

    public Map<Long, Object> getTrainerStorage() {
        return trainerStorage;
    }

    public Map<Long, Object> getTrainingStorage() {
        return trainingStorage;
    }
}
