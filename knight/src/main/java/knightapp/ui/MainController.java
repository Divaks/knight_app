package knightapp.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import knightapp.model.*;
import knightapp.service.KnightService;

import java.util.List;
import java.util.Locale;

public class MainController {

    private static final Logger logger = LoggerFactory.getLogger(MainController.class);

    @FXML private ComboBox<String> typeComboBox;
    @FXML private TextField nameField;
    @FXML private TextField weightField;
    @FXML private TextField costField;
    @FXML private TextField materialField;
    @FXML private TextField statField;

    @FXML private TableView<Ammunition> ammunitionTable;
    @FXML private Label totalCostLabel;
    @FXML private Label totalWeightLabel;
    @FXML private TextField minPriceField;
    @FXML private TextField maxPriceField;

    private KnightService knightService;
    private ObservableList<Ammunition> observableEquipment;

    @FXML
    public void initialize() {
        knightService = new KnightService("Arthur");
        observableEquipment = FXCollections.observableArrayList(knightService.getEquipment());
        ammunitionTable.setItems(observableEquipment);

        if (!typeComboBox.getItems().isEmpty()) {
            typeComboBox.getSelectionModel().selectFirst();
        }
        updateStats();
        logger.info("Графічний інтерфейс успішно ініціалізовано.");
    }

    @FXML
    public void handleCreateAndEquip() {
        try {
            String type = typeComboBox.getValue();
            String name = nameField.getText();
            double weight = Double.parseDouble(weightField.getText());
            double cost = Double.parseDouble(costField.getText());
            String material = materialField.getText();
            int stat = Integer.parseInt(statField.getText());

            Ammunition item = null;
            switch (type) {
                case "Sword": item = new Sword(name, weight, cost, material, stat); break;
                case "Helmet": item = new Helmet(name, weight, cost, material, stat); break;
                case "Shield": item = new Shield(name, weight, cost, material, stat); break;
                case "Cuirass": item = new Cuirass(name, weight, cost, material, stat); break;
            }

            if (item != null) {
                knightService.equipItem(item); // Сервіс сам збереже це в БД
                refreshTable();
                clearInputFields();
                logger.info("Користувач успішно створив та екіпірував предмет: {}", name);
            }

        } catch (NumberFormatException e) {
            logger.warn("Помилка введення числових даних у форму створення предмета.");
            showAlert("Помилка введення", "Будь ласка, переконайтеся, що Вага, Вартість та Стати є числами.");
        } catch (Exception e) {
            logger.error("Непередбачуваний збій під час створення предмета", e);
        }
    }

    @FXML
    public void handleUnequip() {
        Ammunition selectedItem = ammunitionTable.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            knightService.unequipItem(selectedItem);
            refreshTable();
            logger.info("Предмет знято: {}", selectedItem.getName());
        } else {
            showAlert("Помилка виділення", "Будь ласка, оберіть предмет для зняття.");
        }
    }

    private boolean isSortAscending = true;

    @FXML
    public void handleSortByWeight() {
        List<Ammunition> sortedList = knightService.sortByWeight(isSortAscending);

        observableEquipment.setAll(sortedList);

        isSortAscending = !isSortAscending;

        logger.info("Таблицю інтерфейсу успішно відсортовано. Наступний напрямок за зростанням: {}", isSortAscending);
    }

    @FXML
    public void handleFindByPrice() {
        try {
            double min = Double.parseDouble(minPriceField.getText());
            double max = Double.parseDouble(maxPriceField.getText());
            List<Ammunition> filtered = knightService.findByPriceRange(min, max);
            observableEquipment.setAll(filtered);
            logger.info("Пошук за ціною: {}-{}", min, max);
        } catch (NumberFormatException e) {
            showAlert("Помилка введення", "Будь ласка, введіть коректні числа для діапазону цін.");
        }
    }

    @FXML
    public void handleResetFilter() {
        minPriceField.clear();
        maxPriceField.clear();
        refreshTable();
    }

    private void refreshTable() {
        observableEquipment.setAll(knightService.getEquipment());
        updateStats();
    }

    private void updateStats() {
        totalCostLabel.setText(String.format(Locale.US, "%.2f", knightService.getTotalCost()));
        totalWeightLabel.setText(String.format(Locale.US, "%.2f", knightService.getTotalWeight()));
    }

    private void clearInputFields() {
        nameField.clear();
        weightField.clear();
        costField.clear();
        materialField.clear();
        statField.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}