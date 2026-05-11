package pe.edu.upeu.service;

import pe.edu.upeu.model.Estudiante;
import pe.edu.upeu.repository.EstudianteRepository;
import java.util.List;

public class EstudianteServiceImp implements EstudianteService {

    // Traemos el repositorio igual que el profe
    EstudianteRepository repo = EstudianteRepository.getInstance();

    // Singleton para el Service
    private static EstudianteService instance;

    public static EstudianteService getInstance() {
        if (instance == null) {
            instance = new EstudianteServiceImp();
        }
        return instance;
    }

@Override
public void guardarEstudiante(Estudiante estudiante) {
    repo.save(estudiante);
}

@Override
public List<Estudiante> listarEstudiantes() {
    return repo.FindAll();
}

@Override
public void actualizarEstudiante(Estudiante e, String Curp) {
     repo.update(e,Curp); // Esto funcionará cuando crees el método en el repo
}

@Override
public void eliminarEstudiante(String Curp) {
    repo.delete(Curp); // Esto funcionará cuando crees el método en el repo
}
}