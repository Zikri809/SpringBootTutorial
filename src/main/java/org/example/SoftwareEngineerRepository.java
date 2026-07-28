package org.example;

import org.springframework.data.jpa.repository.JpaRepository;

//jpa repo takes in the entity class along with its id data type in the generics
// this class perform operation like an orm with that specified table
public interface SoftwareEngineerRepository extends JpaRepository<SoftwareEngineer, Integer> {
}
