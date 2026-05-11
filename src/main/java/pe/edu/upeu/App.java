package pe.edu.upeu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pe.edu.upeu.config.ConexionSQLite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class App extends Application {
    public static void main(String[] args) {

        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/estudiante.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setTitle("Padrón de Estudiantes - Micronaut & H2");
        stage.setScene(scene);
        stage.show();

    }


}
