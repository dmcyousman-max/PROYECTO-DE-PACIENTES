package paciente.paciente.repositories;

import paciente.paciente.models.Paciente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PacienteRepository {

    private final List<Paciente> listaPaciente = new ArrayList<>();

    // Guardar
    public void savePaciente(Paciente paciente) {
        listaPaciente.add(paciente);
    }

    // Obtener todos
    public List<Paciente> getPaciente() {
        return listaPaciente;
    }

    // Eliminar por nombre
    public void eliminar(Integer id) {
        listaPaciente.removeIf(p -> p.getId().equals(id));
    }

    // Buscar por ID
    public Paciente buscarPorId(Integer id) {
        for (Paciente p : listaPaciente) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    // Actualizar
    public void actualizar(Paciente actualizado) {
        for (int i = 0; i < listaPaciente.size(); i++) {
            if (listaPaciente.get(i).getId().equals(actualizado.getId())) {
                listaPaciente.set(i, actualizado);
                return;
            }
        }
    }
}