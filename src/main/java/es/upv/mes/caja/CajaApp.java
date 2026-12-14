package es.upv.mes.caja;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Locale;

/** Caja de la cafetería: precio, descuento de estudiante y total. */
public class CajaApp extends Application {

    private static final Locale ES = Locale.forLanguageTag("es-ES");

    @Override
    public void start(Stage stage) {
        stage.setScene(new Scene(crearVista(), 280, 200));
        stage.setTitle("Caja cafetería");
        stage.show();
    }

    public static VBox crearVista() {
        TextField precio = new TextField();
        precio.setId("precio");
        precio.setPromptText("Precio");

        CheckBox estudiante = new CheckBox("Estudiante (-20%)");
        estudiante.setId("estudiante");

        Button cobrar = new Button("Cobrar");
        cobrar.setId("cobrar");
        cobrar.disableProperty().bind(precio.textProperty().isEmpty());

        Label total = new Label("—");
        total.setId("total");

        cobrar.setOnAction(e -> {
            // ticket #42: aceptar "2,50" además de "2.50"
            double p = Double.parseDouble(precio.getText().replace(',', '.'));
            if (estudiante.isSelected()) {
                p = aplicarDescuento(p);
            }
            total.setText(String.format(ES, "%.2f €", p));
        });

        VBox raiz = new VBox(10, precio, estudiante, cobrar, total);
        raiz.setPadding(new Insets(16));
        return raiz;
    }

    /** Descuento de estudiante del 20%. */
    static double aplicarDescuento(double precio) {
        return precio * 0.8;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
