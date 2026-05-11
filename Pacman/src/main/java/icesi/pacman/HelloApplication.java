package icesi.pacman;

import icesi.pacman.controller.MenuController;
import icesi.pacman.model.MenuType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/icesi/pacman/view/menu.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Pac-Man");
        stage.setScene(scene);
        stage.setMaximized(true);
        scene.getStylesheets().add(getClass().getResource("/css/menu.css").toExternalForm());
        MenuController controller = fxmlLoader.getController();
        controller.setMode(MenuType.MENU, 0);
        stage.show();
    }
}
