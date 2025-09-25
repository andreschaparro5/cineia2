package com.cineia.viewcontroller.settings;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.IOException;

import com.cineia.Main;

/**
 * Controlador para la vista de eliminación de cuentas
 */
public class DeleteAccountPage {

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Text title;

    @FXML
    private Label idLabel;

    @FXML
    private TextField idField;

    @FXML
    private Text passwordLabel;

    @FXML
    private PasswordField contrasenaField;

    @FXML
    private Label messageErrorField;

    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("auth.delete.account"));
            idLabel.setText(Main.bundleEn.getString("account.id"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("auth.delete.account"));
            idLabel.setText(Main.bundleEs.getString("account.id"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    @FXML
    protected void deleteAccount(ActionEvent event) {
        Scene scene = button1.getScene();

        if (idField.getText().isEmpty()) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyId")
                    : Main.bundleEs.getString("error.emptyId"));
            return;
        } else {
            messageErrorField.setText("");
        }

        try {
            Integer.parseInt(idField.getText());
        } catch (Exception e) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidId")
                    : Main.bundleEs.getString("error.invalidId"));
            return;
        }
        messageErrorField.setText("");

        if (contrasenaField.getText().isEmpty()) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyPassword")
                    : Main.bundleEs.getString("error.emptyPassword"));
            return;
        } else {
            messageErrorField.setText("");
        }

        String[] data = {
                idField.getText(),
                contrasenaField.getText()
        };

        Main.authCtrl.deleteAccount(data);

        // If que devuelve al main page si el usuario elimina el usuario actual
        if(Main.authService.getCurrentUser() == null) {
            try {
                Parent appPage = FXMLLoader.load(
                        getClass().getResource("/com/cineia/views/main-view.fxml")
                );
                scene.setRoot(appPage);
                return;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        try {
            Parent appPage = FXMLLoader.load(
                    getClass().getResource("/com/cineia/views/settings.fxml")
            );
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();

        try {
            Parent appPage = FXMLLoader.load(
                    getClass().getResource("/com/cineia/views/settings.fxml")
            );
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
