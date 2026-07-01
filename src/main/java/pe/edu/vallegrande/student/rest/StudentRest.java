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

    // GET - Listar todos
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        log.info("[Invocar] GET /v1/api/student");
        return ResponseEntity.ok(service.findAll());
    }

    // GET - Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        log.info("[Invocar] GET /v1/api/student/{}", id);
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Crear
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        log.info("[Registrar] POST /v1/api/student - DNI: {}", student.getDni());
        return ResponseEntity.status(201).body(service.save(student));
    }

    // PUT - Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student) {
        log.info("[Actualizar] PUT /v1/api/student/{}", id);
        return service.update(id, student)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE - Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[Eliminar] DELETE /v1/api/student/{}", id);
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
