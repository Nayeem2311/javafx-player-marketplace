package Controller;

import Samples.FileOperations;
import Samples.FrequentMethods;
import Samples.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import server.Main;

import java.util.List;

public class AddplayerController {

    private Main main;
    @FXML
    private Button Addbutton;
    @FXML
    private Button Backbutton;
    @FXML
    private Button Resetbutton;
    @FXML
    private TextField Name;
    @FXML
    private TextField Age;
    @FXML
    private TextField  Height;
    @FXML
    private TextField  Country;
    @FXML
    private TextField  Club;
    @FXML
    private TextField  Position;
    @FXML
    private TextField  JerseyNumber;
    @FXML
    private TextField  WeeklySalary;
    @FXML
    private Label Success;


    public void Addbuttonaction(ActionEvent actionEvent) {
        try {
            // Extract input from text fields
            String playerName = Name.getText();
            String playerAge = Age.getText();
            String playerHeight = Height.getText();
            String playerCountry = Country.getText();
            String playerClub = Club.getText();
            String playerPosition = Position.getText();
            String playerJerseyNumber = JerseyNumber.getText();
            String playerWeeklySalary = WeeklySalary.getText();

            // Parse numeric fields
            int age = Integer.parseInt(playerAge);
            double height = Double.parseDouble(playerHeight);
            int number = Integer.parseInt(playerJerseyNumber);
            double weeklySalary = Double.parseDouble(playerWeeklySalary);

            // Create a Player object
            Player player = new Player(playerName, playerCountry, age, height, playerClub, playerPosition, number, weeklySalary);
            Success.setText("Player Added Successfully");
            // For demonstration, print the Player's details
            System.out.println(player);
            List<Player> playerList = FileOperations.readFromFile();
            playerList.add(player);
            FileOperations.writeToFile(player);

            // Additional logic to handle the player object (e.g., adding to a list or saving to a database) can go here
        } catch (NumberFormatException e) {
            // Handle invalid number formats
            Success.setText("Please enter valid number");
            System.out.println("Error: Please ensure that age, height, jersey number, and weekly salary are valid numbers.");
        } catch (Exception e) {
            // Handle other exceptions
            System.out.println("Error: " + e.getMessage());
        }
    }


    public void Resetbuttonaction(ActionEvent actionEvent) {
        Name.setText(null);
        Age.setText(null);
        Height.setText(null);
        Country.setText(null);
        Club.setText(null);
        Position.setText(null);
        JerseyNumber.setText(null);
        WeeklySalary.setText(null);

    }

    public void Backbuttonaction(ActionEvent actionEvent) {
        try {
            main.showDatabasePage();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void init() {
        FrequentMethods.hover(Addbutton);
        FrequentMethods.hover(Resetbutton);
        FrequentMethods.hover(Backbutton);
    }

    public void load() {
    }

    public void setMain(Main main) {
        this.main = main;
    }
}
