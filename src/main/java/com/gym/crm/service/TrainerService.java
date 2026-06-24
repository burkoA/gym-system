package com.gym.crm.service;

import com.gym.crm.dao.TrainerDao;
import com.gym.crm.model.Trainer;
import com.gym.crm.util.CredentialUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerService {

    private static final Logger log = LoggerFactory.getLogger(TrainerService.class);

    private TrainerDao trainerDao;

    @Autowired
    public void setTrainerDao(TrainerDao trainerDao) {
        this.trainerDao = trainerDao;
    }

    public void create(Trainer trainer) {
        log.info("Creating new trainee profile for: {} {}", trainer.getFirstName(), trainer.getLastName());

        trainer.setUsername(CredentialUtil.generateUsername(
                trainer.getFirstName(), trainer.getLastName()
        ));
        trainer.setPassword(CredentialUtil.generatePassword());
        trainerDao.save(trainer);
    }

    public Trainer update(Trainer trainer) {
        log.info("Attempting to update trainee with ID: {}", trainer.getId());
        if (trainer.getId() == null || trainerDao.findById(trainer.getId()) == null) {
            throw new IllegalArgumentException("Cannot update: Trainer does not exist.");
        }
        trainerDao.save(trainer);
        log.info("Successfully updated trainee with ID: {}", trainer.getId());
        return trainer;
    }

    public Trainer get(Long id) {
        log.info("Fetching trainee with ID: {}", id);
        Trainer trainer = trainerDao.findById(id);
        if (trainer == null) {
            log.warn("No trainee found with ID: {}", id);
        }
        return trainer;
    }

    public List<Trainer> getAll() {
        log.info("Fetching all trainees");
        return trainerDao.findAll();
    }

    public void delete(Long id) {
        log.info("Deleting trainee with ID: {}", id);
        trainerDao.delete(id);
    }
}
