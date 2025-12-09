package org.example.lab7;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HelloController  {
    @FXML
    private Label dateLabel;
    @FXML
    private Label sliderLabel;
    @FXML
    private ColorPicker myColorPicker;
    @FXML
    private Slider mySlider;
    @FXML
    private DatePicker myDatePicker;
    @FXML
    private Button fileChooser;
    @FXML
    private ImageView imgView;
    @FXML
    private AnchorPane scenePane;

    @FXML
    void getDate(ActionEvent event){

        LocalDate myDate = myDatePicker.getValue();
        System.out.println(myDate.toString());
        String dateFormatter= myDate.format(DateTimeFormatter.ofPattern("dd.MM.yyy"));
        dateLabel.setText(dateFormatter);
    }

    @FXML
    void changeColor(ActionEvent event){
        Color myColor = myColorPicker.getValue();
        scenePane.setBackground(new Background(new BackgroundFill(myColor,null,null)));
    }

    @FXML
    public void initialize(){
        mySlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number oldValue, Number newValue) {
                int score = (int) mySlider.getValue();
                sliderLabel.setText(score + " балів");
            }
        });
    }

    @FXML
    void filechooser(ActionEvent event) throws IOException{
        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Get image");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("image","*.png"));
        Stage stage = (Stage) scenePane.getScene().getWindow();

        File file = fileChooser.showOpenDialog(stage);

        if (file !=null){

            URI uri =file.toURI();
            Image image = new Image(uri.toString());
            imgView.setImage(image);
        }
    }


}
