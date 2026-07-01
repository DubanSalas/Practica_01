package pe.edu.vallegrande.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.student.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
