package co.edu.uniremington.elkin.leon.JavierProyect.Controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import co.edu.uniremington.elkin.leon.JavierProyect.Model.Estudiante;
import co.edu.uniremington.elkin.leon.JavierProyect.Repository.RepositoryEstu;

@Controller
@RequestMapping("/web/estudiantes")
public class ControllerWeb {

    @Autowired
    private RepositoryEstu repository;

    //mostrar Lista de estudiantes
    @GetMapping
    public String listar(Model model){
        model.addAttribute("estudiantes", repository.listar());
        return "listar";
    }

    //formulario para crear un nuevo estudiante
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("estudiante", new Estudiante());
        return "form";
    }

    //guardar estudiante
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Estudiante estudiante){
        System.out.println("Recibiendo estudiante: " + estudiante.getNombre());
        if (estudiante.getId() != 0) {
            estudiante.setId(0);
        }
        Estudiante agregado = repository.agregar(estudiante);
        System.out.println("Estudiante agregado con ID: " + agregado.getId());
        return "redirect:/web/estudiantes";
    }

    //formulario para editar un estudiante
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        Estudiante estudiante = repository.obtenerPorId(id);
        model.addAttribute("estudiante", estudiante);
        return "form";
    }

    //Actualizar estudiante
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Estudiante estudiante){
        repository.actualizar(estudiante);
        return "redirect:/web/estudiantes";
    }

    //eliminar estudiante
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        repository.eliminar(id);
        return "redirect:/web/estudiantes";
    }

}
