package paciente.paciente.services;

import paciente.paciente.models.Paciente;
import paciente.paciente.repositories.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    // Guardar
    public void save(Paciente paciente) {
        repository.savePaciente(paciente);
    }

    // Obtener todos
    public List<Paciente> getPaciente() {
        return repository.getPaciente();
    }

    // Eliminar
    public void deletePaciente(Integer id) {
        repository.eliminar(id);
    }

    // Actualizar completo
    public void actualizar(Paciente paciente) {
        Paciente existente = repository.buscarPorId(paciente.getId());

        if (existente == null) {
            System.out.println("No existe el paciente");
            return;
        }

        existente.setNombre(paciente.getNombre());
        existente.setEdad(paciente.getEdad());
        existente.setDiagnostico(paciente.getDiagnostico());
        existente.setAtendido(paciente.isAtendido());
    }

    // Actualizar parcial (PATCH)
    public void actualizarParcial(Integer id, Paciente datos) {
        Paciente existente = repository.buscarPorId(id);

        if (existente == null) {
            System.out.println("Paciente no encontrado");
            return;
        }

        String nombre = datos.getNombre() != null ? datos.getNombre() : existente.getNombre();
        Integer edad = datos.getEdad() != null ? datos.getEdad() : existente.getEdad();
        String diagnostico = datos.getDiagnostico() != null ? datos.getDiagnostico() : existente.getDiagnostico();
        Boolean atendido = datos.getAtendido() != null ? datos.getAtendido() : existente.getAtendido();

        Paciente actualizado = new Paciente(id, nombre, edad, diagnostico, atendido);

        repository.actualizar(actualizado);
    }
}