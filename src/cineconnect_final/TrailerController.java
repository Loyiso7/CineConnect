/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cineconnect_final;

/**
 *
 * @author loyis
 */
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.media.Media;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TrailerController {
 
    @FXML 
    private  MediaView mediaView;
   @FXML
   private Button playButton,pauseButton,resetButton;
   private File file;
   private Media media;
   private MediaPlayer mediaPlayer;
 
@FXML
public void initialize() {

    URL resource = getClass().getResource("Michael.mp4");

    if (resource == null) {
        System.out.println("VIDEO NOT FOUND");
        return;
    }

    System.out.println("VIDEO FOUND: " + resource);

    media = new Media(resource.toExternalForm());

    mediaPlayer = new MediaPlayer(media);

    mediaPlayer.setOnReady(() -> {
        System.out.println("VIDEO READY");
    });

    mediaPlayer.setOnError(() -> {
        System.out.println("PLAYER ERROR: " + mediaPlayer.getError());
    });

    mediaView.setMediaPlayer(mediaPlayer);
}

@FXML
private void playMedia() {

    System.out.println("PLAY BUTTON PRESSED");

    if (mediaPlayer != null) {
        mediaPlayer.play();
    }
}

@FXML
private void pauseMedia() {

    if (mediaPlayer != null) {
        mediaPlayer.pause();
    }
}
@FXML
private void resetMedia() {
    if (mediaPlayer != null) {
        mediaPlayer.stop();
        mediaPlayer.seek(Duration.ZERO);
    }
}

 @FXML
private Button backButton;



@FXML
private void goBack() throws IOException {

    System.out.println("BACK BUTTON PRESSED");

    FXMLLoader loader = new FXMLLoader(
        getClass().getResource("Login.fxml")
    );

    Parent root = loader.load();

    Stage stage = (Stage) backButton.getScene().getWindow();

    stage.setScene(new Scene(root));
    stage.show();
}  
}




