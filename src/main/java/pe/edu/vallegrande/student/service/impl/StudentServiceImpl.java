package pe.edu.vallegrande.student.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.student.model.Student;
import pe.edu.vallegrande.student.repository.StudentRepository;
import pe.edu.vallegrande.student.service.StudentService;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    @Override
    public List<Student> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Student> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Student save(Student student) {
        return repository.save(student);
    }

    @Override
    public Optional<Student> update(Long id, Student studentDetails) {
        return repository.findById(id).map(existing -> {
            existing.setDni(studentDetails.getDni());
            existing.setFirstName(studentDetails.getFirstName());
            existing.setLastName(studentDetails.getLastName());
            existing.setPromotion(studentDetails.getPromotion());
            return repository.save(existing);
        });
    }

    @Override
    public boolean delete(Long id) {
        return repository.findById(id).map(student -> {
            repository.delete(student);
            return true;
        }).orElse(false);
    }
}
