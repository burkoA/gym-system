package com.gym.crm.dao;

import com.gym.crm.model.Trainer;

import java.util.List;

public interface TrainerDao {
    void save(Trainer trainer);
    Trainer findById(Long id);
    List<Trainer> findAll();
    void delete(Long id);
}
