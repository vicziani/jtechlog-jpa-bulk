package employees;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeesService {

    private final EmployeesRepository employeesRepository;

    public void save(Employee employee) {
        employeesRepository.save(employee);
    }

    public void deleteAll() {
        employeesRepository.deleteAll();
    }

    public void raiseSalaries(int amount) {
        employeesRepository.raiseSalary(amount);
    }

    public List<Employee> findAll() {
        return employeesRepository.findAll();
    }
}
