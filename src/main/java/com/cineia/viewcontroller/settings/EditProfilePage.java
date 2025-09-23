package com.cineia.viewcontroller.settings;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.io.IOException;

import com.cineia.Main;
import com.cineia.utils.Validations;

/**
 * Controlador para la vista de edición de perfil
 */
public class EditProfilePage {

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Text title;

    @FXML
    private Label oldIdLabel;

    @FXML
    private TextField oldIdField;

    @FXML
    private Label messageErrorOldIdField;

    @FXML
    private Label newIdLabel;

    @FXML
    private TextField newIdField;

    @FXML
    private Label messageErrorNewIdField;

    @FXML
    private Label nameLabel;

    @FXML
    private TextField nombreField;

    @FXML
    private Label messageErrorNombreField;

    @FXML
    private Label emailLabel;

    @FXML
    private TextField correoField;

    @FXML
    private Label messageErrorCorreoField;

    @FXML
    private Label passwordLabel;

    @FXML
    private PasswordField contrasenaField;

    @FXML
    private Label messageErrorContrasenaField;

    @FXML
    private Label messageErrorField;

    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("settings.edit.profile"));
            oldIdLabel.setText(Main.bundleEn.getString("profile.oldId"));
            newIdLabel.setText(Main.bundleEn.getString("profile.newId"));
            nameLabel.setText(Main.bundleEn.getString("user.name"));
            emailLabel.setText(Main.bundleEn.getString("user.email"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("settings.edit.profile"));
            oldIdLabel.setText(Main.bundleEs.getString("profile.oldId"));
            newIdLabel.setText(Main.bundleEs.getString("profile.newId"));
            nameLabel.setText(Main.bundleEs.getString("user.name"));
            emailLabel.setText(Main.bundleEs.getString("user.email"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    @FXML
    protected void editProfile(ActionEvent event) {
        Scene scene = button1.getScene();

        if ((oldIdField.getText().isEmpty()) &&
            (newIdField.getText().isEmpty()) &&
            (nombreField.getText().isEmpty()) &&
            (correoField.getText().isEmpty()) &&
            (contrasenaField.getText().isEmpty())
        ) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyFields")
                    : Main.bundleEs.getString("error.emptyFields"));
            return;
        } else {
            messageErrorField.setText("");
        }

        try {
            Integer.parseInt(oldIdField.getText());
        } catch (Exception e) {
            messageErrorOldIdField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidId")
                    : Main.bundleEs.getString("error.invalidId"));
            return;
        }
        messageErrorOldIdField.setText("");

        try {
            Integer.parseInt(newIdField.getText());
        } catch (Exception e) {
            messageErrorNewIdField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidId")
                    : Main.bundleEs.getString("error.invalidId"));
            return;
        }
        messageErrorNewIdField.setText("");

        if (nombreField.getText().isEmpty()) {
            messageErrorNombreField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyName")
                    : Main.bundleEs.getString("error.emptyName"));
            return;
        } else {
            messageErrorNombreField.setText("");
        }

        if (!Validations.isValidEmail(correoField.getText())) {
            messageErrorCorreoField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidEmail")
                    : Main.bundleEs.getString("error.invalidEmail"));
            return;
        } else {
            messageErrorCorreoField.setText("");
        }

        if (contrasenaField.getText().isEmpty()) {
            messageErrorContrasenaField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyPassword")
                    : Main.bundleEs.getString("error.emptyPassword"));
            return;
        } else {
            messageErrorContrasenaField.setText("");
        }

        String[] data = {
                oldIdField.getText(),
                newIdField.getText(),
                nombreField.getText(),
                correoField.getText(),
                contrasenaField.getText()
        };

        messageErrorField.setText(Main.appCtrl.editProfile(
                Main.appCtrl.getAuthController().getAuthService().getCurrentUser(),
                data
        ));
    }

    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/settings.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
