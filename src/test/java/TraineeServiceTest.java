import com.gym.crm.dao.TraineeDao;
import com.gym.crm.model.Trainee;
import com.gym.crm.service.TraineeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TraineeServiceTest {

    @Mock
    private TraineeDao traineeDao;

    @InjectMocks
    private TraineeService traineeService;

    private Trainee testTrainee;

    @BeforeEach
    void setUp() {
        testTrainee = new Trainee();
        testTrainee.setId(1L);
        testTrainee.setFirstName("John");
        testTrainee.setLastName("Doe");
    }

    @Test
    void create_ShouldGenerateCredentialsAndSaveTrainee() {
        traineeService.create(testTrainee);

        assertEquals("John.Doe", testTrainee.getUsername(), "Username should be generated correctly");
        assertNotNull(testTrainee.getPassword(), "Password should be generated");
        assertEquals(10, testTrainee.getPassword().length(), "Password should be 10 characters long");
        verify(traineeDao, times(1)).save(testTrainee);
    }

    @Test
    void update_ExistingTrainee_ShouldSaveAndReturnTrainee() {
        when(traineeDao.findById(1L)).thenReturn(testTrainee);

        Trainee updatedTrainee = traineeService.update(testTrainee);

        assertEquals(testTrainee, updatedTrainee);
        verify(traineeDao, times(1)).save(testTrainee);
    }

    @Test
    void update_NonExistingTrainee_ShouldThrowException() {
        when(traineeDao.findById(1L)).thenReturn(null);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            traineeService.update(testTrainee);
        });

        assertEquals("Cannot update: Trainee does not exist.", exception.getMessage());
        verify(traineeDao, never()).save(any(Trainee.class));
    }

    @Test
    void get_ShouldReturnTrainee() {
        when(traineeDao.findById(1L)).thenReturn(testTrainee);

        Trainee result = traineeService.get(1L);

        assertEquals(testTrainee, result);
        verify(traineeDao, times(1)).findById(1L);
    }

    @Test
    void getAll_ShouldReturnListOfTrainees() {
        List<Trainee> trainees = List.of(testTrainee, new Trainee());
        when(traineeDao.findAll()).thenReturn(trainees);

        List<Trainee> result = traineeService.getAll();

        assertEquals(2, result.size());
        verify(traineeDao, times(1)).findAll();
    }

    @Test
    void delete_ShouldCallDaoDelete() {
        traineeService.delete(1L);

        verify(traineeDao, times(1)).delete(1L);
    }
}
