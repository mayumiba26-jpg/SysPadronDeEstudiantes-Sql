package pe.edu.upeu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import pe.edu.upeu.model.Estudiante;
import pe.edu.upeu.service.EstudianteService;
import pe.edu.upeu.service.EstudianteServiceImp;

public class EstudianteController {
    @FXML private Button btnGuardar, btnActualizar, btnLimpiar, btnEliminar;
    @FXML private TextField txtCurp, txtNombre, txtEscuela, txtTutor, txtTelefono, txtBuscar;
    @FXML private ComboBox<String> cbNivel;
    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, String> colCurp, colNombre, colNivel;

    private EstudianteService service = EstudianteServiceImp.getInstance();
    String curp = "";

    @FXML
    public void initialize() {
        definirColumnas();
        listar();
        configurarEventos();

        cbNivel.getItems().addAll("Primaria", "Secundaria", "Bachillerato");

        // --- EL BUSCADOR VA AQUÍ (Dentro de initialize) ---
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            tablaEstudiantes.getItems().setAll(
                    service.listarEstudiantes().stream()
                            .filter(e -> e.getNombreCompleto().toLowerCase().contains(newValue.toLowerCase()) ||
                                    e.getCurp().contains(newValue))
                            .toList()
            );
        });
    }

    // --- ACCIÓN ELIMINAR (Conectado al botón rojo) ---
    @FXML
    private void accionEliminar() {
        if (!curp.equals("")) {
            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Eliminar Estudiante");
            confirmacion.setHeaderText(null);
            confirmacion.setContentText("¿Estás seguro de eliminar a este estudiante?");

            if (confirmacion.showAndWait().get() == ButtonType.OK) {
                service.eliminarEstudiante(curp);
                listar();
                limpiar();
                desacActBotton(true);
                mostrarAlerta("Éxito", "Estudiante eliminado correctamente");
            }
        } else {
            mostrarAlerta("Aviso", "Selecciona un estudiante de la tabla primero");
        }
    }

    private void configurarEventos() {
        tablaEstudiantes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            // CORRECCIÓN: Debe ser si newSelection NO es nulo
            if (newSelection != null) {
                curp = newSelection.getCurp();

                txtCurp.setText(newSelection.getCurp());
                txtNombre.setText(newSelection.getNombreCompleto());
                cbNivel.setValue(newSelection.getNivelEducativo());
                txtEscuela.setText(newSelection.getEscuelaProcedencia());
                txtTutor.setText(newSelection.getNombreTutor());
                txtTelefono.setText(newSelection.getTelefonoTutor());
                desacActBotton(false);
            }
        });
    }

    @FXML
    private void handleActualizar() {
        if (!curp.equals("")) {
            Estudiante e = tablaEstudiantes.getSelectionModel().getSelectedItem();
            e.setNombreCompleto(txtNombre.getText());
            e.setNivelEducativo(cbNivel.getValue());
            e.setEscuelaProcedencia(txtEscuela.getText());
            e.setNombreTutor(txtTutor.getText());
            e.setTelefonoTutor(txtTelefono.getText());

            service.actualizarEstudiante(e, curp);
            listar();
            limpiar();
            desacActBotton(true);
            mostrarAlerta("Éxito", "Estudiante actualizado");
        }
    }

    @FXML
    private void accionGuardar() {
        if (txtCurp.getText().isEmpty() || txtNombre.getText().isEmpty()) {
            mostrarAlerta("Error", "CURP y Nombre son obligatorios");
            return;
        }

        Estudiante nuevo = new Estudiante(
                txtCurp.getText(), txtNombre.getText(), cbNivel.getValue(),
                txtEscuela.getText(), txtTutor.getText(), txtTelefono.getText()
        );

        service.guardarEstudiante(nuevo);
        listar();
        limpiar();
    }

    // --- OTROS MÉTODOS DE APOYO ---

    private void definirColumnas() {
        colCurp.setCellValueFactory(new PropertyValueFactory<>("curp"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colNivel.setCellValueFactory(new PropertyValueFactory<>("nivelEducativo"));
    }

    private void listar() {
        tablaEstudiantes.getItems().setAll(service.listarEstudiantes());
    }

    private void desacActBotton(boolean estado) {
        btnActualizar.setDisable(estado);
        btnEliminar.setDisable(estado);
        btnGuardar.setDisable(!estado);
    }

    @FXML
    private void limpiar() {
        txtCurp.clear();
        txtNombre.clear();
        txtEscuela.clear();
        txtTutor.clear();
        txtTelefono.clear();
        cbNivel.setValue(null);
        tablaEstudiantes.getSelectionModel().clearSelection();
        curp = "";
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.show();
    }
}