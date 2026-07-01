package pe.edu.vallegrande.student.service;

import pe.edu.vallegrande.student.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> findAll();
    Optional<Student> findById(Long id);
    Student save(Student student);
    Optional<Student> update(Long id, Student studentDetails);
    boolean delete(Long id);
}
