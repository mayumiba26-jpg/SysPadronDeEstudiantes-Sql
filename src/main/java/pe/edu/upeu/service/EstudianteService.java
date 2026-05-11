package pe.edu.upeu.service;

import pe.edu.upeu.model.Estudiante;
import java.util.List;



public interface EstudianteService {
    void guardarEstudiante(Estudiante estudiante); // save
    List<Estudiante> listarEstudiantes();         // findAll
    void actualizarEstudiante(Estudiante e, String curp); // update
    void eliminarEstudiante(String curp);           // delete
}