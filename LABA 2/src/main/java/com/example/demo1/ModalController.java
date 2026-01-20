package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Контролер модального вікна (e1.fxml).
 */
public class ModalController {

    @FXML private TextField nameField;
    @FXML private TextField phoneField;

    private boolean okClicked = false;

    public void setInitialContact(Contact contact) {
        if (contact != null) {
            nameField.setText(contact.getName());
            phoneField.setText(contact.getPhone());
        }
    }

    public boolean isOkClicked() {
        return okClicked;
    }

    public Contact getResultContact() {
        return new Contact(nameField.getText().trim(), phoneField.getText().trim());
    }

    @FXML
    private void onOk(ActionEvent event) {
        if (!validate()) return;
        okClicked = true;
        close();
    }

    @FXML
    private void onCancel(ActionEvent event) {
        okClicked = false;
        close();
    }

    private boolean validate() {
        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        String phone = phoneField.getText() == null ? "" : phoneField.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Alert a = new Alert(Alert.AlertType.WARNING);
            a.setTitle("Перевірка даних");
            a.setHeaderText("Заповніть поля");
            a.setContentText("Ім'я та номер телефону не можуть бути порожніми.");
            a.initOwner((Stage) nameField.getScene().getWindow());
            a.showAndWait();
            return false;
        }
        return true;
    }

    private void close() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
    }
}
