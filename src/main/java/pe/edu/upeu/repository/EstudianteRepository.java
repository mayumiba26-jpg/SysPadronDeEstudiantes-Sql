package pe.edu.upeu.repository;

import pe.edu.upeu.config.ConexionSQLite;
import pe.edu.upeu.model.Estudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {
    public Connection con = new ConexionSQLite().conectar();
    PreparedStatement ps;
    ResultSet rs;

    public static EstudianteRepository getInstance() {
        return new EstudianteRepository();
    }

    List<Estudiante> lista = new ArrayList<>();
    // 1. CREATE (save)
    public void save(Estudiante estudiante) {
        String Sql="INSERT INTO estudiante ( curp, nombre, nivel, escuela, tutor, telefono) VALUES (?,?,?,?,?,?);";
        try{
            ps=con.prepareStatement(Sql);
            ps.setString(1, estudiante.getCurp());
            ps.setString(2, estudiante.getNombreCompleto()); // Asegúrate que el método se llame así en Estudiante.java
            ps.setString(3, estudiante.getNivelEducativo());
            ps.setString(4, estudiante.getEscuelaProcedencia());
            ps.setString(5, estudiante.getNombreTutor());
            ps.setString(6, estudiante.getTelefonoTutor());
            ps.executeUpdate();

        }catch(Exception e){
            throw new RuntimeException(e);
        }


        lista.add(estudiante);
    }

    // 2. READ (FindAll)
    public List<Estudiante> FindAll() {
        lista = new ArrayList<>();
        try {
            ps = con.prepareStatement("select * from estudiante");
            rs = ps.executeQuery();

            while (rs.next()) {
                Estudiante e = new Estudiante();
                e.setCurp(rs.getString("curp"));
                e.setNombreCompleto(rs.getString("nombre")); // Cambiado
                e.setNivelEducativo(rs.getString("nivel"));  // Cambiado
                e.setEscuelaProcedencia(rs.getString("escuela")); // Cambiado
                e.setNombreTutor(rs.getString("tutor")); // Cambiado
                e.setTelefonoTutor(rs.getString("telefono")); // Cambiado



                lista.add(e);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    // 3. UPDATE
    public void update(Estudiante e, String curpAnterior) {
        // El "WHERE curp=?" es OBLIGATORIO para saber a qué estudiante actualizar
        String sql = "UPDATE estudiante SET curp=?, nombre=?, nivel=?, escuela=?, tutor=?, telefono=? WHERE curp=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, e.getCurp());
            ps.setString(2, e.getNombreCompleto());
            ps.setString(3, e.getNivelEducativo());
            ps.setString(4, e.getEscuelaProcedencia());
            ps.setString(5, e.getNombreTutor());
            ps.setString(6, e.getTelefonoTutor());
            ps.setString(7, curpAnterior); // Usamos el curp que recibimos para identificar la fila

            ps.executeUpdate(); // ¡Esta línea es la que guarda los cambios!
        } catch (Exception ex) {
            throw new RuntimeException("Error al actualizar: " + ex.getMessage());
        }
    }

    // 4. DELETE
    public void delete(String curp) {
        String sql = "DELETE FROM estudiante WHERE curp=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, curp);

            ps.executeUpdate(); // Ejecutamos la eliminación
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar: " + e.getMessage());
        }
    }
}
