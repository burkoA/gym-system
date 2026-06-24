package com.gym.crm.dao.impl;

import com.gym.crm.dao.TraineeDao;
import com.gym.crm.model.Trainee;
import com.gym.crm.storage.Storage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TraineeDaoImpl implements TraineeDao {

    private Storage storage;

    @Autowired
    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void save(Trainee trainee) {
        storage.getTraineeStorage().put(trainee.getId(), trainee);
    }

    @Override
    public Trainee findById(Long id) {
        return (Trainee) storage.getTraineeStorage().get(id);
    }

    @Override
    public List<Trainee> findAll() {
        return new ArrayList<>(storage.getTraineeStorage()
                .values().stream()
                .map(Trainee.class::cast)
                .toList());
    }

    @Override
    public void delete(Long id) {
        storage.getTraineeStorage().remove(id);
    }
}
