package es.upv.mes.caja;

import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isDisabled;
import static org.testfx.matcher.control.LabeledMatchers.hasText;

@ExtendWith(ApplicationExtension.class)
class CajaAppTest {

    @Start
    void start(Stage stage) {
        stage.setScene(new Scene(CajaApp.crearVista(), 280, 200));
        stage.show();
    }

    @Test
    void cobraElPrecioNormal(FxRobot robot) {
        robot.clickOn("#precio").write("2.50");
        robot.clickOn("#cobrar");

        verifyThat("#total", hasText("2,50 €"));
    }

    @Test
    void estudiantePagaUn20PorCientoMenos(FxRobot robot) {
        robot.clickOn("#precio").write("2.50");
        robot.clickOn("#estudiante");
        robot.clickOn("#cobrar");

        verifyThat("#total", hasText("2,00 €"));
    }

    @Test
    void sinPrecioNoSePuedeCobrar(FxRobot robot) {
        verifyThat("#cobrar", isDisabled());
    }
}
