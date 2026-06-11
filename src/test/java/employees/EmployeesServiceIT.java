package employees;

import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.transaction.BeforeTransaction;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class EmployeesServiceIT {

    @Autowired
    private EmployeesService employeesService;

    @BeforeEach
//    @BeforeTransaction
    void setUp() {
        employeesService.deleteAll();
        employeesService.save(new Employee("John Doe", 100));
        employeesService.save(new Employee("Jack Doe", 200));
    }

    @Test
//    @Transactional
    public void raiseSalaries() {
        employeesService.findAll(); // Ha ez van, ez már a persistence context-et feltölti, elbukik
        employeesService.raiseSalaries(10);
        assertThat(employeesService.findAll())
                .extracting(Employee::getName, Employee::getSalary)
                .contains(
                        Tuple.tuple("John Doe", 110),
                        Tuple.tuple("Jack Doe", 210)
                        );
    }
}
