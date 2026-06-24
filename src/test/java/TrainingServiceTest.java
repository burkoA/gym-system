import com.gym.crm.dao.TrainingDao;
import com.gym.crm.model.Training;
import com.gym.crm.model.TrainingType;
import com.gym.crm.service.TrainingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrainingServiceTest {

    @Mock
    private TrainingDao trainingDao;

    @InjectMocks
    private TrainingService trainingService;

    private Training testTraining;

    @BeforeEach
    void setUp() {
        testTraining = new Training();
        testTraining.setId(1L);
        testTraining.setTraineeId(10L);
        testTraining.setTrainerId(20L);
        testTraining.setTrainingName("Morning Cardio");
        testTraining.setTrainingDate(LocalDate.now());
        testTraining.setTrainingDuration(60.0);
        testTraining.setTrainingType(new TrainingType(1L, "Cardio"));
    }

    @Test
    void createTraining_ValidTraining_ShouldSave() {
        trainingService.createTraining(testTraining);
        verify(trainingDao, times(1)).save(testTraining);
    }

    @Test
    void createTraining_NullTraining_ShouldThrowException() {
        assertThrows(NullPointerException.class, () -> trainingService.createTraining(null));
    }

    @Test
    void createTraining_NullTraineeId_ShouldThrowException() {
        testTraining.setTraineeId(null);
        assertThrows(IllegalArgumentException.class, () -> trainingService.createTraining(testTraining));
    }

    @Test
    void createTraining_InvalidDuration_ShouldThrowException() {
        testTraining.setTrainingDuration(0);
        assertThrows(IllegalArgumentException.class, () -> trainingService.createTraining(testTraining));
    }

    @Test
    void getTraining_ShouldReturnTraining() {
        when(trainingDao.findById(1L)).thenReturn(testTraining);
        Training result = trainingService.getTraining(1L);
        assertEquals(testTraining, result);
    }

    @Test
    void getAllTrainings_ShouldReturnList() {
        when(trainingDao.findAll()).thenReturn(List.of(testTraining));
        List<Training> result = trainingService.getAllTrainings();
        assertEquals(1, result.size());
    }
}