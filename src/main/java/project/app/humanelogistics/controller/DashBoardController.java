package project.app.humanelogistics.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class DashBoardController {

    @FXML
    private BorderPane rootPane;

    @FXML
    private VBox topBox, leftBox, centerBox;

    @FXML
    private ImageView imgLogo ;

    @FXML
    private TextField searchField;

    @FXML
    private Button searchButton;

    @FXML
    private Button informationButton;



    @FXML
    public void initialize() {
        leftBox.prefWidthProperty().bind(rootPane.widthProperty().multiply(0.05));
        centerBox.prefWidthProperty().bind(rootPane.widthProperty().multiply(0.95));

        topBox.prefWidthProperty().bind(rootPane.widthProperty());
        topBox.prefHeightProperty().bind(rootPane.heightProperty().multiply(0.05));

        searchField.prefWidthProperty().bind(rootPane.widthProperty().multiply(0.85));
        searchButton.prefWidthProperty().bind(rootPane.widthProperty().multiply(0.1));

        centerBox.prefHeightProperty().bind(rootPane.heightProperty().subtract(topBox.prefHeightProperty()));
        Image img = new Image(getClass().getResourceAsStream("/project/app/humanelogistics/logo.png"));
        imgLogo.setImage(img);

        informationButton.setOnAction(event -> showInfo());
    }
    public void showInfo()
    {

        centerBox.getChildren().clear();

        Text title = new Text("Developer Introduction");

        Text info = new Text(
                "Hi! I'm Hải Nam, the developer of this application.\n" +
                        "This project was built using JavaFX and FXML.\n" +
                        "It demonstrates basic GUI design and controller interaction."
        );
        Text members = new Text("Here are our developers:");


        HBox membersBox = new HBox();
        membersBox.getStyleClass().add("membersbox-style");

        VBox mem1 = new VBox();

        Text name1 = new Text("Messi");

        ImageView img1 = new ImageView();
        img1.setImage(new Image(getClass().getResourceAsStream("/project/app/humanelogistics/picture1.jpg")));
        img1.setFitHeight(300);
        img1.setFitWidth(300);
        img1.getStyleClass().add("img-style");

        mem1.getChildren().addAll(name1, img1);
        mem1.getStyleClass().add("mem-style");

        VBox mem2 = new VBox();

        Text name2 = new Text("Ronaldo");

        ImageView img2 = new ImageView();
        img2.setImage(new Image(getClass().getResourceAsStream("/project/app/humanelogistics/picture2.jpg")));
        img2.setFitHeight(300);
        img2.setFitWidth(300);
        img1.getStyleClass().add("img-style");

        mem2.getChildren().addAll(name2, img2);
        mem2.getStyleClass().add("mem-style");

        VBox mem3 = new VBox();

        Text name3 = new Text("Trump");

        ImageView img3 = new ImageView();
        img3.setImage(new Image(getClass().getResourceAsStream("/project/app/humanelogistics/picture3.jpg")));
        img3.setFitHeight(300);
        img3.setFitWidth(300);
        img1.getStyleClass().add("img-style");

        mem3.getChildren().addAll(name3, img3);
        mem3.getStyleClass().add("mem-style");

        
        membersBox.getChildren().addAll(mem1, mem2, mem3);
        centerBox.getChildren().addAll(title, info,members,membersBox);
    }
}
