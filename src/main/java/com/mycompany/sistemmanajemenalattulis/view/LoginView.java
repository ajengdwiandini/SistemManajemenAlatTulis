
package com.mycompany.sistemmanajemenalattulis.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    public void tampilkan(Stage stage) {
        Label judul = new Label("SISTEM MANAJEMEN ALAT TULIS");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #AD5682;");

        Label keterangan = new Label("Silakan masuk ke akun Anda");
        keterangan.setStyle("-fx-font-size: 14px; -fx-text-fill: #777777;");

        TextField username = new TextField();
        username.setPromptText("Masukkan Username");
        username.setPrefWidth(260);

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan Password");
        password.setPrefWidth(260);

        Label pesan = new Label();
        pesan.setStyle("-fx-text-fill: #D64575;");

        Button tombolLogin = new Button("LOGIN");
        tombolLogin.setPrefWidth(260);
        tombolLogin.setStyle("-fx-background-color: #D98CB2; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");

        Runnable prosesLogin = () -> {
            if (username.getText().equals("admin")
                    && password.getText().equals("12345")) {
                DashboardView dashboard = new DashboardView();
                dashboard.tampilkan(stage);
            } else {
                pesan.setText("Username atau password salah!");
            }
        };

        tombolLogin.setOnAction(event -> prosesLogin.run());
        password.setOnAction(event -> prosesLogin.run());

        tombolLogin.setOnMouseEntered(event ->
                tombolLogin.setStyle("-fx-background-color: #B96891; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));

        tombolLogin.setOnMouseExited(event ->
                tombolLogin.setStyle("-fx-background-color: #D98CB2; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setVgap(15);
        form.add(username, 0, 0);
        form.add(password, 0, 1);
        form.add(tombolLogin, 0, 2);

        VBox layout = new VBox(18, judul, keterangan, form, pesan);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(35));
        layout.setStyle("-fx-background-color: #FFF0F6;");

        Scene scene = new Scene(layout, 700, 500);

        stage.setTitle("Login - Sistem Manajemen Alat Tulis");
        stage.setScene(scene);
        stage.show();
    }
}
