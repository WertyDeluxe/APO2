package icesi.pacman.controller;

import icesi.pacman.model.MenuType;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MenuController {
    @FXML
    private StackPane rootPane;

    @FXML
    private ImageView bgImage;
    @FXML
    private Label titleTxt;
    @FXML
    private Label scoreTxt;
    @FXML
    private Button playBtn;
    @FXML
    private Button optionsBtn;
    @FXML
    private Button exitBtn;

    @FXML
    public void initialize() {

        bgImage.setImage(new Image(getClass().getResource("/images/Pacman.png").toExternalForm()));
        bgImage.fitWidthProperty().bind(rootPane.widthProperty());
        bgImage.fitHeightProperty().bind(rootPane.heightProperty());

    }

    public void setMode(MenuType mode, int score) {

        switch (mode) {

            case MENU:
                titleTxt.setText("PAC-MAN");
                scoreTxt.setVisible(false);

                playBtn.setText("Jugar");
                optionsBtn.setText("Opciones");
                exitBtn.setText("Salir");
                break;

            case WIN:
                titleTxt.setText("¡VICTORIA!");
                scoreTxt.setVisible(true);
                scoreTxt.setText("Puntaje: " + score);

                playBtn.setText("Jugar de nuevo");
                optionsBtn.setVisible(false);   // no usar opciones aquí
                exitBtn.setText("Salir");
                break;

            case LOSE:
                titleTxt.setText("DERROTA...");
                scoreTxt.setVisible(true);
                scoreTxt.setText("Puntaje: " + score);

                playBtn.setText("Intentar de nuevo");
                optionsBtn.setVisible(false);
                exitBtn.setText("Salir");
                break;
        }
    }

    @FXML
    public void playGame(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/icesi/pacman/view/level1.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Pac-Man");
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e){
            e.printStackTrace();
        }
        ((Stage) exitBtn.getScene().getWindow()).close();
    }

    @FXML
    public void exitGame(){
        Platform.exit();
    }


}
