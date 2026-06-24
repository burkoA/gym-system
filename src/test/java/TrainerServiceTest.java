import com.gym.crm.dao.TrainerDao;
import com.gym.crm.model.Trainer;
import com.gym.crm.service.TrainerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrainerServiceTest {

    @Mock
    private TrainerDao trainerDao;

    @InjectMocks
    private TrainerService trainerService;

    private Trainer testTrainer;

    @BeforeEach
    void setUp() {
        testTrainer = new Trainer();
        testTrainer.setId(1L);
        testTrainer.setFirstName("Jane");
        testTrainer.setLastName("Smith");
        testTrainer.setSpecialization("Yoga");
    }

    @Test
    void create_ShouldGenerateCredentialsAndSaveTrainer() {
        trainerService.create(testTrainer);

        assertEquals("Jane.Smith", testTrainer.getUsername());
        assertNotNull(testTrainer.getPassword());
        assertEquals(10, testTrainer.getPassword().length());
        verify(trainerDao, times(1)).save(testTrainer);
    }

    @Test
    void update_ExistingTrainer_ShouldSaveAndReturnTrainer() {
        when(trainerDao.findById(1L)).thenReturn(testTrainer);

        Trainer updatedTrainer = trainerService.update(testTrainer);

        assertEquals(testTrainer, updatedTrainer);
        verify(trainerDao, times(1)).save(testTrainer);
    }

    @Test
    void update_NonExistingTrainer_ShouldThrowException() {
        when(trainerDao.findById(1L)).thenReturn(null);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            trainerService.update(testTrainer);
        });

        assertEquals("Cannot update: Trainer does not exist.", exception.getMessage());
        verify(trainerDao, never()).save(any(Trainer.class));
    }

    @Test
    void get_ShouldReturnTrainer() {
        when(trainerDao.findById(1L)).thenReturn(testTrainer);

        Trainer result = trainerService.get(1L);

        assertEquals(testTrainer, result);
        verify(trainerDao, times(1)).findById(1L);
    }

    @Test
    void getAll_ShouldReturnListOfTrainers() {
        List<Trainer> trainers = List.of(testTrainer, new Trainer());
        when(trainerDao.findAll()).thenReturn(trainers);

        List<Trainer> result = trainerService.getAll();

        assertEquals(2, result.size());
        verify(trainerDao, times(1)).findAll();
    }

    @Test
    void delete_ShouldCallDaoDelete() {
        trainerService.delete(1L);
        verify(trainerDao, times(1)).delete(1L);
    }
}