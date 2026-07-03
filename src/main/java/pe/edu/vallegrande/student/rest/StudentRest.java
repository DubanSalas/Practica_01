package pe.edu.vallegrande.student.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.student.model.Student;
import pe.edu.vallegrande.student.service.StudentService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/api/student")
@RequiredArgsConstructor
public class StudentRest {

    private final StudentService service;

    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        List<Student> students = service.findAll();
        students.forEach(s -> log.info("[Invocar] DNI: {}, Nombre: {} {}, Promoción: {}, Fecha: {}",
                s.getDni(), s.getFirstName(), s.getLastName(), s.getPromotion(), s.getDate()));
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(s -> {
                    log.info("[Invocar] DNI: {}, Nombre: {} {}, Promoción: {}, Fecha: {}",
                            s.getDni(), s.getFirstName(), s.getLastName(), s.getPromotion(), s.getDate());
                    return ResponseEntity.ok(s);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        Student saved = service.save(student);
        log.info("[Registrar] DNI: {}, Nombre: {} {}, Promoción: {}, Fecha: {}",
                saved.getDni(), saved.getFirstName(), saved.getLastName(), saved.getPromotion(), saved.getDate());
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student) {
        return service.update(id, student)
                .map(s -> {
                    log.info("[Actualizar] DNI: {}, Nombre: {} {}, Promoción: {}, Fecha: {}",
                            s.getDni(), s.getFirstName(), s.getLastName(), s.getPromotion(), s.getDate());
                    return ResponseEntity.ok(s);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[Eliminar] ID: {}", id);
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
