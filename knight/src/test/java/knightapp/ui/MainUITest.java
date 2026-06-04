package knightapp.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import knightapp.db.AmmunitionDAO;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.ApplicationTest;
import knightapp.Main;
import knightapp.model.Ammunition;
import knightapp.TestResultNotifier;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(TestResultNotifier.class)
public class MainUITest extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
        new AmmunitionDAO().clearAllForKnight(1);

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/views/main_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    @BeforeEach
    public void setUpItems() {
        // Тепер БД і таблиця гарантовано порожні, додаємо 2 тестові предмети
        clickOn("#typeComboBox").clickOn("Sword");
        clickOn("#nameField").write("Heavy Sword");
        clickOn("#weightField").write("5.0");
        clickOn("#costField").write("300");
        clickOn("#materialField").write("Iron");
        clickOn("#statField").write("40");
        clickOn("Create & Equip");

        clickOn("#typeComboBox").clickOn("Helmet");
        clickOn("#nameField").write("Light Helm");
        clickOn("#weightField").write("1.0");
        clickOn("#costField").write("100");
        clickOn("#materialField").write("Leather");
        clickOn("#statField").write("10");
        clickOn("Create & Equip");
    }

    @Test
    public void testSortByWeight() {
        clickOn("Sort by Weight");
        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        assertEquals("Light Helm", table.getItems().get(0).getName());
    }

    @Test
    public void testFindByPriceAndReset() {
        clickOn("#minPriceField").write("50");
        clickOn("#maxPriceField").write("200");
        clickOn("Find by Price");

        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        assertEquals(1, table.getItems().size());
        assertEquals("Light Helm", table.getItems().get(0).getName());

        clickOn("Reset Filter");
        assertEquals(2, table.getItems().size());
    }

    @Test
    public void testUnequipItem() {
        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        table.getSelectionModel().selectFirst();
        clickOn("Unequip Selected");
        assertEquals(1, table.getItems().size());
    }

    @Test
    public void testTotalLabelsUpdate() {
        Label costLabel = lookup("#totalCostLabel").queryAs(Label.class);
        Label weightLabel = lookup("#totalWeightLabel").queryAs(Label.class);
        // Виправлено на крапки!
        assertEquals("400.00", costLabel.getText());
        assertEquals("6.00", weightLabel.getText());
    }

    @Test
    public void testCreateShieldAndCuirass() {
        clickOn("#typeComboBox").clickOn("Shield");
        clickOn("#nameField").write("Wood Shield");
        clickOn("#weightField").write("2.0");
        clickOn("#costField").write("50");
        clickOn("#materialField").write("Wood");
        clickOn("#statField").write("15");
        clickOn("Create & Equip");

        clickOn("#typeComboBox").clickOn("Cuirass");
        clickOn("#nameField").write("Steel Cuirass");
        clickOn("#weightField").write("10.0");
        clickOn("#costField").write("500");
        clickOn("#materialField").write("Steel");
        clickOn("#statField").write("60");
        clickOn("Create & Equip");

        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        assertEquals(4, table.getItems().size());
    }

    @Test
    public void testInvalidPriceFilterAlert() {
        clickOn("#minPriceField").write("abc");
        clickOn("Find by Price");
        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        assertEquals(2, table.getItems().size());
    }

    @Test
    public void testUnequipWithoutSelectionAlert() {
        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        table.getSelectionModel().clearSelection();
        clickOn("Unequip Selected");
        assertEquals(2, table.getItems().size());
    }

    @Test
    public void testInvalidInputAlert() {
        clickOn("#typeComboBox").clickOn("Sword");
        clickOn("#nameField").write("Error Sword");
        clickOn("#weightField").write("abc");
        clickOn("#costField").write("100");
        clickOn("#materialField").write("Steel");
        clickOn("#statField").write("10");
        clickOn("Create & Equip");

        TableView<Ammunition> table = lookup("#ammunitionTable").queryAs(TableView.class);
        assertEquals(2, table.getItems().size());
    }

    @AfterAll
    public static void tearDownAll() {
        TestResultNotifier.sendDynamicReport();
    }
}