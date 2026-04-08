package paciente.paciente.controllers;

import paciente.paciente.models.Paciente;
import paciente.paciente.services.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    // Crear (POST)
    @PostMapping
    public void save(@RequestBody Paciente paciente) {
        service.save(paciente);
    }

    // Obtener todos (GET)
    @GetMapping
    public List<Paciente> getPaciente() {
        return service.getPaciente();
    }

    // Eliminar (DELETE)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.deletePaciente(id);
    }

    // Actualizar completo (PUT)
    @PutMapping("/{id}")
    public void actualizar(@PathVariable Integer id, @RequestBody Paciente paciente) {
        paciente.setId(id);
        service.actualizar(paciente);
    }

    // Actualizar parcial (PATCH)
    @PatchMapping("/{id}")
    public void actualizarParcial(@PathVariable Integer id, @RequestBody Paciente datos) {
        service.actualizarParcial(id, datos);
    }
}