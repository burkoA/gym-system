package com.gym.crm.dao.impl;

import com.gym.crm.dao.TrainerDao;
import com.gym.crm.model.Trainer;
import com.gym.crm.storage.Storage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TrainerDaoImpl implements TrainerDao {

    private Storage storage;

    @Autowired
    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void save(Trainer trainer) {
        storage.getTrainerStorage().put(trainer.getId(), trainer);
    }

    @Override
    public Trainer findById(Long id) {
        return (Trainer) storage.getTrainerStorage().get(id);
    }

    @Override
    public List<Trainer> findAll() {
        return new ArrayList<>(storage.getTrainerStorage().values().stream()
                .map(Trainer.class::cast)
                .toList());
    }

    @Override
    public void delete(Long id) {
        storage.getTrainerStorage().remove(id);
    }
}
