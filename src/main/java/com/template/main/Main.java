package com.template.main;

import com.template.controller.MainController;
import com.template.model.validador.IMembrosValidador;
import com.template.model.validador.MembrosValidador;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader =
                new FXMLLoader(
                        Main.class.getResource(
                                "/com/template/main.fxml"
                        )
                );

        // Fábrica de Controllers
        loader.setControllerFactory(
                tipo -> {

                    if (tipo == MainController.class) {

                        // Criação da implementação concreta
                        IMembrosValidador validador =
                                new MembrosValidador();

                        // Injeção da dependência
                        return new MainController(
                                validador
                        );
                    }

                    try {

                        return tipo
                                .getDeclaredConstructor()
                                .newInstance();

                    } catch (Exception e) {

                        throw new RuntimeException(
                                "Erro ao criar Controller.",
                                e
                        );
                    }
                }
        );

        Scene scene =
                new Scene(loader.load());

        stage.setTitle(
                "Comunidade Recado"
        );

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {

        launch();
    }
}