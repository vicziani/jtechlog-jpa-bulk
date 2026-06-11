package employees;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface EmployeesRepository extends JpaRepository<Employee, Long> {

    @Transactional
    @Modifying //(clearAutomatically = true, flushAutomatically = true)
    @Query("""
        update Employee e
           set e.salary = e.salary + :amount
    """)
    int raiseSalary(@Param("amount") int amount);
}
