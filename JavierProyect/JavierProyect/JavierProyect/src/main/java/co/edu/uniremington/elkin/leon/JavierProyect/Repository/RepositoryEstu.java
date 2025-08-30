package co.edu.uniremington.elkin.leon.JavierProyect.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import co.edu.uniremington.elkin.leon.JavierProyect.Model.Estudiante;

@Repository
public class RepositoryEstu {

    private List<Estudiante> estudiantes;
    private int nextId = 4;//porque ya precargamos 3

    public RepositoryEstu() {
        // Datos precargados
        Estudiante[] inicial = {
            new Estudiante(1, "Maria Gomez", "mayo1212@gmail.com"), 
            new Estudiante(2, "Carlos Perez", "carp@hotmail.com"),
            new Estudiante(3, "Ana Torres", "antorres526@gmail.com")
        };

        //convertir arreglo a lista dianmica
            estudiantes = new ArrayList<>(java.util.Arrays.asList(inicial));
        }

    public List<Estudiante> listar(){
        return estudiantes;
    }

    public Estudiante obtenerPorId(int id) {
        for (Estudiante e : estudiantes) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null; // No encontrado
    }

    public Estudiante agregar (Estudiante estudiante) {
        estudiante.setId(nextId++);
        estudiantes.add(estudiante);
        System.out.println("Estudiante agregado: " + estudiante.getNombre() + " - " + estudiante.getCorreo());
        return estudiante;
    }

    public void actualizar (Estudiante estudiante) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getId() == estudiante.getId()) {
                estudiantes.set(i, estudiante);
                return;
            }
        }
    }

    public void eliminar (int id) {
        estudiantes.removeIf(e -> e.getId() == id);
    }
}
