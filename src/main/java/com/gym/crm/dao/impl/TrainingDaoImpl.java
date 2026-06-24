package com.gym.crm.dao.impl;

import com.gym.crm.dao.TrainingDao;
import com.gym.crm.model.Training;
import com.gym.crm.storage.Storage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TrainingDaoImpl implements TrainingDao {

    private Storage storage;

    @Autowired
    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void save(Training training) {
        storage.getTrainingStorage().put(training.getId(), training);
    }

    @Override
    public Training findById(Long id) {
        return (Training) storage.getTrainingStorage().get(id);
    }

    @Override
    public List<Training> findAll() {
        return new ArrayList<>(storage.getTrainingStorage().values().stream()
                .map(Training.class::cast)
                .toList());
    }

    @Override
    public void delete(Long id) {
        storage.getTrainingStorage().remove(id);
    }
}
