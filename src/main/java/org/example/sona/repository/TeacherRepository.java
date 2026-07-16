package org.example.sona.repository;

import org.example.sona.entity.Marketing;
import org.example.sona.entity.Teacher;
import org.example.sona.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher,Integer> {

    //Optional<Teacher>findByEmail(String email);
    Optional<Teacher> findByUser(Users user);
}
