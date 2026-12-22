package Controller;

import Samples.FileOperations;
import Samples.FrequentMethods;
import Samples.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import server.Main;

import java.util.List;

public class MenuController {
    private Main main;
     @FXML
     private Button Searchbutton;
     @FXML
     private Button Addbutton;
     @FXML
     private Button exit;
    @FXML
    private Button countrywiseplayer;
    public void init() {
        FrequentMethods.hover(Searchbutton);
        FrequentMethods.hover(Addbutton);
        FrequentMethods.hover(exit);
        FrequentMethods.hover(countrywiseplayer);
    }

    public void load() {
    }




    @FXML
    void Countrywiseplayer(ActionEvent event) throws Exception {
        String club="nym";
        List<Player> ClubPlayerList= FileOperations.readFromFile();
        try {
            main.showCountryPlayerCount(club,ClubPlayerList);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void SearchAction(ActionEvent actionEvent) {
        try {
            main.showSearchPage("nayeem");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void AddAction(ActionEvent actionEvent) {
        try {
            main.showAddPlayerPage();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void exitaction(ActionEvent actionEvent) {
        try {
            main.showLoginPage();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void setMain(Main main) {
        this.main = main;
    }
}
