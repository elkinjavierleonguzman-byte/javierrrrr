package co.edu.uniremington.elkin.leon.JavierProyect.Controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.uniremington.elkin.leon.JavierProyect.Model.Estudiante;
import co.edu.uniremington.elkin.leon.JavierProyect.Repository.RepositoryEstu;

@RequestMapping("/estudiantes")
@RestController
public class EstudiantesController {

    @Autowired
    private RepositoryEstu repository;

    //mostrar Lista
    @GetMapping
    public List<Estudiante> listar(){
        // Asegúrate que repository.listar() nunca retorna null
        return repository.listar();
    }

    //obtener por id
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable int id) {
        Estudiante estudiante = repository.obtenerPorId(id);
        if (estudiante == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(estudiante);
    }

    //agregar estudiante
    @PostMapping
    public Estudiante agregar(@RequestBody Estudiante estudiante) {
        return repository.agregar(estudiante);
    }

    //actualizar estudiante
    @PutMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable int id, @RequestBody Estudiante estudiante) {
        estudiante.setId(id);
        // Opcional: verifica si existe antes de actualizar
        if (repository.obtenerPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        repository.actualizar(estudiante);
        return ResponseEntity.ok().build();
    }

    //eliminar estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (repository.obtenerPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        repository.eliminar(id);
        return ResponseEntity.ok().build();
    }
}

