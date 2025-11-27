import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    private Label savedLabel;
    private Timeline timeline;
    private int seconds = 0;
    private Label timerLabel;


    @Override
    public void start(Stage stage) throws Exception {
        //Textfält för medlemsuppgifter
        TextField firstNameField = new TextField();
        TextField lastNameField = new TextField();
        TextField phoneNumberField = new TextField();
        TextField addressField = new TextField();

        //Etiketter
        Label firstNameLabel = new Label("Förnamn");
        Label lastNameLabel = new Label("Efternamn");
        Label phoneNumberLabel = new Label("Telefonnummer");
        Label addressLabel = new Label("Adress");


        //Knapp för att spara medlem samt information
        Button saveButton = new Button("Spara medlem");
        savedLabel = new Label();

        //Hantering för knappen
        saveButton.setOnAction(e -> {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String phonenumber = phoneNumberField.getText();
            String address = addressField.getText();

            savedLabel.setText("Spara: " + firstName + " " + lastName + ", " + phonenumber + ", " + address);
        });
        //---Tidtagarur---
        timerLabel = new Label(formatTime(seconds));
        timerLabel.setStyle("-fx-text-fill: white, -fx-font-size: 24px");

        Button startButton = new Button("Start");
        startButton.setOnAction(e -> startTimer());

        Button stopButton = new Button("Stopp");
        stopButton.setOnAction(e -> stopTimer());

        HBox stopwatchBox = new HBox(10, timerLabel, startButton, stopButton);
        stopwatchBox.setStyle("-fx-alignment: CENTER;");

        //VBox-Layout
        VBox root = new VBox(10); //10 pixlars mellanrum
        root.getChildren().addAll(
                firstNameLabel, firstNameField,
                lastNameLabel, lastNameField,
                phoneNumberLabel, phoneNumberField,
                addressLabel, addressField,
                saveButton,
                savedLabel,
                new Separator(),
                stopwatchBox
        );

        Scene scene = new Scene(root, 650, 500);
        stage.setTitle("Medlems information");
        stage.setScene(scene);
        stage.show();

    }

    //Startar tidtagaruret
    private void startTimer() {
        if (timeline == null || timeline.getStatus() != Timeline.Status.RUNNING) {
            timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
                seconds++;
                timerLabel.setText(formatTime(seconds));

            }));
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        }
    }

    //Stoppar tidtagaruret
    private void stopTimer() {
        if (timeline != null) {
            timeline.stop();
        }
    }

    //Formaterar sekundet till timmar:minuter:sekunder
    private String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }


    public static void main(String[] args) {
        launch(args);
    }
}