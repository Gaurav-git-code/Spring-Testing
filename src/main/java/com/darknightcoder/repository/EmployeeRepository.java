package com.darknightcoder.repository;

import com.darknightcoder.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Optional<Employee> findByEmail(String email);
    //index based JPQL
    @Query("select e from Employee e where firstName = ?1 and lastName = ?2")
    Employee findByJPQL(String firstName, String lastName);
    //Named param based JPQL
    @Query(value = "select e from Employee e where firstName =:firstName and lastName =:lastName")
    Employee findByJPQLNamedParam(@Param("firstName") String firstName,@Param("lastName") String lastName);
    //Native Sql with Index Param
    @Query(value = "select * from employee e where e.first_name =?1 and last_name =?2",nativeQuery = true)
    Employee findByNativeSql(String firstName, String lastName);
    //Native Sql with Named Param
    @Query(value = "select * from employee e where e.first_name =:firstName and last_name =:lastName",nativeQuery = true)
    Employee findByNativeSqlNamedParam(@Param("firstName") String firstName,@Param("lastName") String lastName);
}
