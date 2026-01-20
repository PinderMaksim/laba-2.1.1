package com.example.demo1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

/**
 * "Батьківський" контролер головного вікна.
 * Тут реалізовано:
 * - відкриття модального вікна (e1.fxml)
 * - JavaFX Alerts
 */
public class MainController {

    @FXML private TextField searchField;
    @FXML private TableView<Contact> table;
    @FXML private TableColumn<Contact, String> colName;
    @FXML private TableColumn<Contact, String> colPhone;
    @FXML private Label countLabel;

    private final ObservableList<Contact> data = FXCollections.observableArrayList(
            new Contact("Іван Петренко", "+380991112233"),
            new Contact("Юлія Іванова", "+380671234567"),
            new Contact("Олег Коваль", "+380501234000")
    );

    @FXML
    private void initialize() {
        colName.setCellValueFactory(c -> c.getValue().nameProperty());
        colPhone.setCellValueFactory(c -> c.getValue().phoneProperty());

        table.setItems(data);
        updateCount();

        // Простий фільтр "пошуку" по введенню
        searchField.textProperty().addListener((obs, oldV, newV) -> applyFilter(newV));
    }

    @FXML
    private void onSearch(ActionEvent event) {
        applyFilter(searchField.getText());
        showInfo("Пошук", "Фільтр застосовано.");
    }

    @FXML
    private void onAdd(ActionEvent event) {
        openModal("Додати контакт", null);
    }

    @FXML
    private void onEdit(ActionEvent event) {
        Contact selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Редагування", "Виберіть запис у таблиці.");
            return;
        }
        openModal("Редагувати контакт", selected);
    }

    @FXML
    private void onDelete(ActionEvent event) {
        Contact selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Видалення", "Виберіть запис у таблиці.");
            return;
        }

        Optional<ButtonType> result = showConfirm(
                "Підтвердження",
                "Видалити запис?",
                "Ви впевнені, що хочете видалити: " + selected.getName() + "?"
        );

        if (result.isPresent() && result.get() == ButtonType.OK) {
            data.remove(selected);
            updateCount();
            showInfo("Готово", "Запис видалено.");
        }
    }

    /**
     * Відкриття модального вікна (пункт 2 завдання).
     */
    private void openModal(String title, Contact contactToEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("e1.fxml"));
            Parent root = loader.load();

            ModalController controller = loader.getController();
            controller.setInitialContact(contactToEdit);

            Stage owner = (Stage) searchField.getScene().getWindow();
            Stage modalStage = new Stage();
            modalStage.setTitle(title);
            modalStage.initOwner(owner);
            modalStage.initModality(Modality.WINDOW_MODAL);
            modalStage.setResizable(false);
            modalStage.setScene(new Scene(root));

            // Показати й чекати закриття
            modalStage.showAndWait();

            // Якщо користувач натиснув ОК — забрати дані
            if (controller.isOkClicked()) {
                Contact fromModal = controller.getResultContact();
                if (contactToEdit == null) {
                    data.add(fromModal);
                } else {
                    contactToEdit.setName(fromModal.getName());
                    contactToEdit.setPhone(fromModal.getPhone());
                    table.refresh();
                }
                updateCount();
                showInfo("Успішно", "Дані збережено.");
            }

        } catch (IOException e) {
            e.printStackTrace();
            showError("Помилка", "Не вдалося відкрити модальне вікно", e.getMessage());
        }
    }

    private void applyFilter(String query) {
        String q = (query == null) ? "" : query.trim().toLowerCase();
        if (q.isEmpty()) {
            table.setItems(data);
            updateCount();
            return;
        }
        ObservableList<Contact> filtered = data.filtered(c ->
                c.getName().toLowerCase().contains(q) || c.getPhone().toLowerCase().contains(q)
        );
        table.setItems(filtered);
        countLabel.setText("Кількість записів: " + filtered.size());
    }

    private void updateCount() {
        countLabel.setText("Кількість записів: " + data.size());
    }

    // ---------- Alerts (пункт 3 завдання) ----------

    private void showInfo(String title, String content) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.initOwner((Stage) searchField.getScene().getWindow());
        a.showAndWait();
    }

    private void showWarning(String title, String content) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.initOwner((Stage) searchField.getScene().getWindow());
        a.showAndWait();
    }

    private void showError(String title, String header, String content) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(header);
        a.setContentText(content);
        a.initOwner((Stage) searchField.getScene().getWindow());
        a.showAndWait();
    }

    private Optional<ButtonType> showConfirm(String title, String header, String content) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle(title);
        a.setHeaderText(header);
        a.setContentText(content);
        a.initOwner((Stage) searchField.getScene().getWindow());
        return a.showAndWait();
    }
}
