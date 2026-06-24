package com.gym.crm.service;

import com.gym.crm.dao.TraineeDao;
import com.gym.crm.model.Trainee;
import com.gym.crm.util.CredentialUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TraineeService {

    private static final Logger log = LoggerFactory.getLogger(TraineeService.class);

    private TraineeDao traineeDao;

    @Autowired
    public void setTraineeDao(TraineeDao traineeDao) {
        this.traineeDao = traineeDao;
    }

    public void create(Trainee trainee) {
        log.info("Creating new trainee profile for: {} {}", trainee.getFirstName(), trainee.getLastName());

        trainee.setUsername(CredentialUtil.generateUsername(
                trainee.getFirstName(), trainee.getLastName()
        ));
        trainee.setPassword(CredentialUtil.generatePassword());
        traineeDao.save(trainee);
        log.info("Successfully created trainee with username: {}", trainee.getUsername());
    }

    public Trainee update(Trainee trainee) {
        log.info("Attempting to update trainee with ID: {}", trainee.getId());
        if (trainee.getId() == null || traineeDao.findById(trainee.getId()) == null) {
            throw new IllegalArgumentException("Cannot update: Trainee does not exist.");
        }
        traineeDao.save(trainee);
        log.info("Successfully updated trainee with ID: {}", trainee.getId());
        return trainee;
    }

    public Trainee get(Long id) {
        log.info("Fetching trainee with ID: {}", id);
        Trainee trainee = traineeDao.findById(id);
        if (trainee == null) {
            log.warn("No trainee found with ID: {}", id);
        }
        return trainee;
    }

    public List<Trainee> getAll() {
        log.info("Fetching all trainees");
        return traineeDao.findAll();
    }

    public void delete(Long id) {
        log.info("Deleting trainee with ID: {}", id);
        traineeDao.delete(id);
    }
}
