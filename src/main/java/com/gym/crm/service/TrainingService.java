package com.gym.crm.service;

import com.gym.crm.dao.TrainingDao;
import com.gym.crm.model.Training;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingService {
    private static final Logger log = LoggerFactory.getLogger(TrainingService.class);

    private TrainingDao trainingDao;

    @Autowired
    public void setTrainingDao(TrainingDao trainingDao) {
        this.trainingDao = trainingDao;
    }

    public void createTraining(Training training) {
        log.info("Creating training: {}", training.getTrainingName());

        validateTraining(training);

        trainingDao.save(training);
        log.info("Training created with id={}", training.getId());
    }

    public Training getTraining(Long id) {
        log.info("Fetching training with id={}", id);

        Training training = trainingDao.findById(id);

        if (training == null) {
            log.warn("Training not found with id={}", id);
        }

        return training;
    }

    public List<Training> getAllTrainings() {
        log.info("Fetching all trainings");
        return trainingDao.findAll();
    }

    private void validateTraining(Training training) {
        if (training == null) {
            throw new IllegalArgumentException("Training cannot be null");
        }

        if (training.getTraineeId() == null) {
            throw new IllegalArgumentException("Trainee ID is required");
        }

        if (training.getTrainerId() == null) {
            throw new IllegalArgumentException("Trainer ID is required");
        }

        if (training.getTrainingName() == null || training.getTrainingName().isBlank()) {
            throw new IllegalArgumentException("Training name is required");
        }

        if (training.getTrainingDate() == null) {
            throw new IllegalArgumentException("Training date is required");
        }

        if (training.getTrainingDuration() <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
    }
}
