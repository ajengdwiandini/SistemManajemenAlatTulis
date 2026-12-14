package com.mycompany.sistemmanajemenalattulis;

import com.mycompany.sistemmanajemenalattulis.view.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

public class HelloAplication extends Application {

    @Override
    public void start(Stage stage) {
        LoginView login = new LoginView();
        login.tampilkan(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
