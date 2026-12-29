package cineconnect_final;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.media.Media;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Controller {

    private Stage stage;
    private Scene scene;

    // =====================================================
    // MAIN
    // =====================================================

    @FXML
    private ImageView myImage;

    @FXML
    private Button myButton;


    // =====================================================
    // LOGIN
    // =====================================================

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;


    // =====================================================
    // SIGN UP
    // =====================================================

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Button createAccountButton;

    @FXML
    private Button loginButton;


    // =====================================================
    // PURCHASING
    // =====================================================

    @FXML
    private TextField nameField;

    @FXML
    private TextField surnameField;

    @FXML
    private TextField contactField;

    @FXML
    private ComboBox<String> movieComboBox;

    @FXML
    private TextField numberOfTicketsField;


    // =====================================================
    // PIE CHART
    // =====================================================

    @FXML
    private PieChart myPieChart;


    // =====================================================
    // MAIN → LOGIN
    // =====================================================

    @FXML
    private void goToLogin(ActionEvent event) {

        try {

            loadPage(event, "Login.fxml");

        } catch (IOException e) {

            e.printStackTrace();

            showAlert(
                Alert.AlertType.ERROR,
                "Error",
                "Could not open the Login page."
            );
        }
    }


    // =====================================================
    // LOGIN
    // =====================================================

    @FXML
    private void handleLogin(ActionEvent event) {

        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.equals("admin") && password.equals("1234")) {
            messageLabel.setText("Login successful!");
            openMovieSelection(event);
        } else {
            messageLabel.setText("Invalid username or password.");
        }
        
    }


    // =====================================================
    // CLEAR LOGIN
    // =====================================================

    @FXML
    private void handleClear() {

        usernameField.clear();
        passwordField.clear();
        messageLabel.setText("");
    }


    // =====================================================
    // LOGIN → SIGN UP
    // =====================================================

    @FXML
    private void goToSignUp(ActionEvent event) {

        try {

            loadPage(event, "SignUp.fxml");

        } catch (IOException e) {

            e.printStackTrace();

            showAlert(
                Alert.AlertType.ERROR,
                "Error",
                "Could not open the Sign Up page."
            );
        }
    }


    // =====================================================
    // SIGN UP
    // =====================================================

    @FXML
    private void createAccount(ActionEvent event) {

        String fullName =
            fullNameField.getText();

        String email =
            emailField.getText();

        String password =
            passwordField.getText();

        String confirmPassword =
            confirmPasswordField.getText();


        if (fullName.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
                || confirmPassword.isEmpty()) {

            showAlert(
                Alert.AlertType.ERROR,
                "Error",
                "Please fill in all fields."
            );

            return;
        }


        if (!email.contains("@")) {

            showAlert(
                Alert.AlertType.ERROR,
                "Invalid Email",
                "Please enter a valid email address."
            );

            return;
        }


        if (password.length() < 6) {

            showAlert(
                Alert.AlertType.ERROR,
                "Password Error",
                "Password must contain at least 6 characters."
            );

            return;
        }


        if (!password.equals(confirmPassword)) {

            showAlert(
                Alert.AlertType.ERROR,
                "Password Error",
                "Passwords do not match."
            );

            return;
        }


        showAlert(
            Alert.AlertType.INFORMATION,
            "Account Created",
            "Account created successfully!\n"
            + "Welcome, " + fullName + "!"
        );


        fullNameField.clear();
        emailField.clear();
        passwordField.clear();
        confirmPasswordField.clear();

       try {
    FileWriter fileWriter = new FileWriter("accounts.txt", true);
    PrintWriter writer = new PrintWriter(fileWriter);

    writer.println("Full Name: " + fullName);
    writer.println("Email: " + email);
    writer.println("Password: " + password);
    writer.println("-------------------------");

    writer.close();

       } catch (IOException e) {
         e.printStackTrace();
    showAlert(
        Alert.AlertType.ERROR,
        "File Error",
        "Could not save account information."
    );
    }
       /* // Return to Login
        try {

            loadPage(event, "Login.fxml");

        } catch (IOException e) {

            e.printStackTrace();

        }*/
       openMovieSelection(event);
    }


    // =====================================================
    // MOVIE SELECTION
    // =====================================================

    private String selectedMovie;


    private void openMovieSelection(ActionEvent event) {

        Alert confirm = new Alert(
            Alert.AlertType.CONFIRMATION,
            "Hey, would you like to pick a movie?",
            ButtonType.YES,
            ButtonType.NO
        );

        confirm.setTitle("Movie Invitation");

        confirm.showAndWait();


        if (confirm.getResult() == ButtonType.NO) {

            Alert goodbye = new Alert(
                Alert.AlertType.INFORMATION,
                "Byee, come back another time"
            );

            goodbye.showAndWait();

            return;
        }


        ComboBox<String> movieBox =
            new ComboBox<>();


        movieBox.getItems().addAll(
            "Avengers",
            "Black Panther",
            "Avatar",
            "Mission Impossible",
            "Inside Out"
        );


        movieBox.setValue("Avengers");


        Button selectButton =
            new Button("Select");


        selectButton.setOnAction(e -> {

            selectedMovie =
                movieBox.getValue();


            Alert result = new Alert(
                Alert.AlertType.INFORMATION,
                "You chose: " + selectedMovie
            );

            result.showAndWait();


            // Movie → Seat Selection
            openSeatSelection();
        });


        VBox layout =
            new VBox(
                10,
                movieBox,
                selectButton
            );


        Scene movieScene =
            new Scene(
                layout,
                300,
                180
            );


        stage =
            (Stage)
            ((Node) event.getSource())
            .getScene()
            .getWindow();


        stage.setTitle("Movie Selection");

        stage.setScene(movieScene);

        stage.show();
    }


    // =====================================================
    // SEAT SELECTION
    // =====================================================

    private boolean[][] reserved =
        new boolean[5][10];


    private void openSeatSelection() {

        GridPane grid =
            new GridPane();


        grid.setHgap(5);
        grid.setVgap(5);


        for (int row = 0; row < 5; row++) {

            for (int col = 0; col < 10; col++) {

                char letter =
                    (char) ('A' + row);


                String seatName =
                    letter + String.valueOf(col + 1);


                Button seat =
                    new Button(seatName);


                seat.setPrefSize(
                    60,
                    40
                );


                seat.setStyle(
                    "-fx-background-color: green;"
                );


                int r = row;
                int c = col;


                seat.setOnAction(e -> {

                    if (reserved[r][c]) {

                        Alert alert =
                            new Alert(
                                Alert.AlertType.ERROR
                            );


                        alert.setContentText(
                            seatName
                            + " is already reserved."
                        );


                        alert.showAndWait();

                    } else {

                        reserved[r][c] = true;


                        seat.setStyle(
                            "-fx-background-color: red;"
                        );
                    }
                });


                grid.add(
                    seat,
                    col,
                    row
                );
            }
        }


        Button purchaseButton =
            new Button(
                "Proceed to Purchase"
            );


        purchaseButton.setOnAction(e -> {

            try {

                loadPage(
                    e,
                    "purchasing.fxml"
                );

            } catch (IOException ex) {

                ex.printStackTrace();

                showAlert(
                    Alert.AlertType.ERROR,
                    "Error",
                    "Could not open the purchasing page."
                );
            }
        });


        VBox layout =
            new VBox(
                15,
                grid,
                purchaseButton
            );


        Scene seatScene =
            new Scene(
                layout,
                700,
                400
            );


        Stage seatStage =
            new Stage();


        seatStage.setTitle(
            "Seat Selection"
        );


        seatStage.setScene(
            seatScene
        );


        seatStage.show();
    }


    // =====================================================
    // PURCHASING
    // =====================================================

    
    @FXML
public void initialize() {

    if (movieComboBox != null) {

        movieComboBox.getItems().addAll(
            "Avengers",
            "Black Panther",
            "Avatar",
            "Mission Impossible",
            "Inside Out"
        );
    }

}
    @FXML
    private void handlePurchase(ActionEvent event) {

        String name =
            nameField.getText();

        String surname =
            surnameField.getText();

        String contact =
            contactField.getText();

        String movie =
            movieComboBox.getValue();


        int numberOfTickets;


        try {

            numberOfTickets =
                Integer.parseInt(
                    numberOfTicketsField.getText()
                );

        } catch (NumberFormatException e) {

            showAlert(
                Alert.AlertType.ERROR,
                "Invalid Number",
                "Please enter a valid number of tickets."
            );

            return;
        }


        double pricePerTicket =
            50.00;


        double total =
            numberOfTickets
            * pricePerTicket;

          try {
    FileWriter fileWriter = new FileWriter("purchases.txt", true);
    PrintWriter writer = new PrintWriter(fileWriter);

    writer.println("Name: " + name);
    writer.println("Surname: " + surname);
    writer.println("Contact: " + contact);
    writer.println("Movie: " + movie);
    writer.println("Tickets: " + numberOfTickets);
    writer.println("Total: R" + total);
    writer.println("-------------------------");

    writer.close();

} catch (IOException e) {
    e.printStackTrace();
    showAlert(
        Alert.AlertType.ERROR,
        "File Error",
        "Could not save purchase information."
    );
    }
        showAlert(
            Alert.AlertType.INFORMATION,
            "Purchase Successful",
            "Name: " + name
            + "\nSurname: " + surname
            + "\nContact: " + contact
            + "\nMovie: " + movie
            + "\nTickets: " + numberOfTickets
            + "\nTotal: R" + total
        );
    }


    // =====================================================
    // PIE CHART
    // =====================================================

    @FXML
    private void handleShowPieChart(
            ActionEvent event) {

        int num = 3000;


        ObservableList<PieChart.Data>
            pieChartData =
                FXCollections.observableArrayList(

                    new PieChart.Data(
                        "Movies ",
                        num
                    ),

                    new PieChart.Data(
                        "Popcorn",
                        1500
                    ),

                    new PieChart.Data(
                        "Candy",
                        300
                    ),

                    new PieChart.Data(
                        "Sodas",
                        100
                    )
                );


        if (myPieChart != null) {

            myPieChart.setData(
                pieChartData
            );

            myPieChart.setVisible(
                true
            );
        }
    }


    // =====================================================
    // GENERAL PAGE LOADER
    // =====================================================

    private void loadPage(
            ActionEvent event,
            String fxmlFile)
            throws IOException {

        Parent root =
            FXMLLoader.load(
                getClass()
                    .getResource(fxmlFile)
            );


        stage =
            (Stage)
            ((Node) event.getSource())
            .getScene()
            .getWindow();


        scene =
            new Scene(root);


        stage.setScene(scene);

        stage.show();
    }


    // =====================================================
    // ALERT
    // =====================================================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert =
            new Alert(type);


        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
    
    //====================================================
    // trailer
    // ===================================================
   
 
    


 //============================================
 // opening the staff screen
 //============================================

 public void switchToScene2(ActionEvent event) throws IOException{
       Parent root = FXMLLoader.load(getClass().getResource("Expenditures.fxml"));  
       stage = (Stage)((Node)event.getSource()).getScene().getWindow();
       scene = new Scene(root);
       stage.setScene(scene);
       stage.show();
       

 }
 //============================================
// opening the staff screen
//============================================
 @FXML
private void goToTrailer1(ActionEvent event) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("trailer1.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.show();

    } catch (IOException e) {
        e.printStackTrace();
    }
}
 // back to login
 @FXML
private Button backButton;

@FXML
private void goBack() throws IOException {

    FXMLLoader loader = new FXMLLoader(
        getClass().getResource("Login.fxml")
    );

    Parent root = loader.load();

    Stage stage = (Stage) backButton.getScene().getWindow();

    stage.setScene(new Scene(root));
    stage.show();
}
 
 
 
 
 
 
}









 

 


