package lab07b;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Lab07B extends Application {

    private int currentIndex = 0;
    private double speed = 2.0;
    private boolean isPlaying = false;
    private Timeline timeline;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        Label topLabel = new Label("ImageSlideShow");
        BorderPane.setMargin(topLabel, new Insets(20));
        root.setTop(topLabel);

        Label rightLabel = new Label();
        BorderPane.setMargin(rightLabel, new Insets(20));
        root.setRight(rightLabel);

        Label leftLabel = new Label();
        BorderPane.setMargin(leftLabel, new Insets(20));
        root.setLeft(leftLabel);

        Label imageLabel = new Label();
        VBox vb = new VBox(imageLabel);
        vb.setAlignment(Pos.CENTER);
        root.setCenter(vb);

        String imagePathPrefix = "file:src/images/";
        String imageExtension = ".jpg";

        Image[] images = new Image[20];
        for (int i = 0; i < images.length; i++) {
            int imageNumber = 101 + i;
            String filePath = imagePathPrefix + imageNumber + imageExtension;
            images[i] = new Image(filePath);
            if (images[i].isError()) {
                System.out.println("Could not load image: " + filePath);
            } else {
                System.out.println("Loaded: " + filePath);
            }
        }
        ImageView imageView = new ImageView(images[currentIndex]);
        imageView.setFitWidth(200);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);
        imageLabel.setGraphic(imageView);

        Button playBtn = new Button("Play");
        Button speedUpBtn = new Button("Speed Up");
        Button slowDownBtn = new Button("Slow Down");

        timeline = new Timeline(new KeyFrame(Duration.seconds(speed), e -> {
            currentIndex = (currentIndex + 1) % images.length;
            imageView.setImage(images[currentIndex]);
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);

        playBtn.setOnAction(e -> {
            if (isPlaying) {
                timeline.pause();
                playBtn.setText("Play");
            } else {
                timeline.play();
                playBtn.setText("Pause");
            }
            isPlaying = !isPlaying;
        });

        speedUpBtn.setOnAction(e -> {
            if (speed > 0.5) {
                speed -= 0.5;
                restartTimeline(images, imageView);
            }
        });

        slowDownBtn.setOnAction(e -> {
            speed += 0.5;
            restartTimeline(images, imageView);
        });

        HBox buttonBox = new HBox(10, playBtn, speedUpBtn, slowDownBtn);
        buttonBox.setAlignment(Pos.CENTER);

        Label bottomLabel = new Label("Status: Ready");
        //root.setAlignment(bottomLabel, Pos.CENTER);
        root.setBottom(new VBox(buttonBox, bottomLabel));

        Scene scene = new Scene(root, 300, 350);
        stage.setTitle("ImageSlideshow");
        stage.setScene(scene);
        stage.show();
    }

    private void restartTimeline(Image[] images, ImageView imageView) {
        boolean wasPlaying = isPlaying;
        timeline.stop();
        timeline.getKeyFrames().setAll(new KeyFrame(Duration.seconds(speed), e -> {
            currentIndex = (currentIndex + 1) % images.length;
            imageView.setImage(images[currentIndex]);
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        if (wasPlaying) {
            timeline.play();
        }
    }
}
