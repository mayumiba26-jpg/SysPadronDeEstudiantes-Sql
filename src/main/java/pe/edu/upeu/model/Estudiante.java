package pe.edu.upeu.model;

public class Estudiante {
    private String curp;
    private String nombreCompleto;
    private String nivelEducativo;
    private String escuelaProcedencia;
    private String nombreTutor;
    private String telefonoTutor;

    // Constructor
    public Estudiante(String curp, String nombreCompleto, String nivelEducativo,
                      String escuelaProcedencia, String nombreTutor, String telefonoTutor) {
        this.curp = curp;
        this.nombreCompleto = nombreCompleto;
        this.nivelEducativo = nivelEducativo;
        this.escuelaProcedencia = escuelaProcedencia;
        this.nombreTutor = nombreTutor;
        this.telefonoTutor = telefonoTutor;
    }
    // Constructor vacío (Indispensable para que funcione el Repositorio)
    public Estudiante() {
    }
    // --- GETTERS ---
    public String getCurp() { return curp; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getNivelEducativo() { return nivelEducativo; }
    public String getEscuelaProcedencia() { return escuelaProcedencia; }
    public String getNombreTutor() { return nombreTutor; }
    public String getTelefonoTutor() { return telefonoTutor; }

    // --- SETTERS (ESTO ES LO QUE FALTA Y CAUSA EL ERROR) ---
    public void setCurp(String curp) { this.curp = curp; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public void setNivelEducativo(String nivelEducativo) { this.nivelEducativo = nivelEducativo; }
    public void setEscuelaProcedencia(String escuelaProcedencia) { this.escuelaProcedencia = escuelaProcedencia; }
    public void setNombreTutor(String nombreTutor) { this.nombreTutor = nombreTutor; }
    public void setTelefonoTutor(String telefonoTutor) { this.telefonoTutor = telefonoTutor; }
}