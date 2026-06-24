package com.gym.crm.storage;

import com.gym.crm.model.Trainee;
import com.gym.crm.model.Trainer;
import com.gym.crm.model.Training;
import com.gym.crm.model.TrainingType;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;

@Component
public class StorageInitializer {

    private Storage storage;

    @Value("${storage.filepath}")
    private String dataFilePath;

    @Autowired
    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    @PostConstruct
    public void init() {
        System.out.println("Initializing storage from file: " + dataFilePath);

        try (BufferedReader br = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split(",");
                String type = parts[0].toUpperCase();

                switch (type) {
                    case "TRAINEE":
                        Trainee trainee = new Trainee();
                        trainee.setId(Long.parseLong(parts[1].trim()));
                        trainee.setFirstName(parts[2].trim());
                        trainee.setLastName(parts[3].trim());
                        trainee.setUsername(parts[4].trim());
                        trainee.setPassword(parts[5].trim());
                        trainee.setActive(Boolean.parseBoolean(parts[6].trim()));
                        trainee.setDateOfBirth(LocalDate.parse(parts[7].trim()));
                        trainee.setAddress(parts[8].trim());
                        storage.getTraineeStorage().put(trainee.getId(), trainee);
                        break;

                    case "TRAINER":
                        Trainer trainer = new Trainer();
                        trainer.setId(Long.parseLong(parts[1].trim()));
                        trainer.setFirstName(parts[2].trim());
                        trainer.setLastName(parts[3].trim());
                        trainer.setUsername(parts[4].trim());
                        trainer.setPassword(parts[5].trim());
                        trainer.setActive(Boolean.parseBoolean(parts[6].trim()));
                        trainer.setSpecialization(parts[7].trim());
                        storage.getTrainerStorage().put(trainer.getId(), trainer);
                        break;

                    case "TRAINING":
                        Training training = new Training();
                        training.setId(Long.parseLong(parts[1].trim()));
                        training.setTrainerId(Long.parseLong(parts[2].trim()));
                        training.setTraineeId(Long.parseLong(parts[3].trim()));
                        training.setTrainingName(parts[4].trim());
                        TrainingType trainingType = new TrainingType(
                                Long.parseLong(parts[5].trim()),
                                parts[6].trim()
                        );
                        training.setTrainingType(trainingType);
                        training.setTrainingDate(LocalDate.parse(parts[7].trim()));
                        training.setTrainingDuration(Double.parseDouble(parts[8].trim()));
                        storage.getTrainingStorage().put(training.getId(), training);
                        break;

                    default:
                        System.err.println("Unknown record type: " + type);
                }
            }
            System.out.println("Storage initialized: "
                    + storage.getTraineeStorage().size() + " trainee(s), "
                    + storage.getTrainerStorage().size() + " trainer(s), "
                    + storage.getTrainingStorage().size() + " training(s).");
        } catch (Exception e) {
            System.err.println("Error initializing storage: " + e.getMessage());
        }
    }
}
