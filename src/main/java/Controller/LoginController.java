package Controller;

import BuySell.GetPlayer;
import Samples.FrequentMethods;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Line;
import Helper.Login;
import Helper.SocketWrapper;
import server.Main;

import java.io.IOException;

public class LoginController {
    private Main main;
    private SocketWrapper socketWrapper;

    @FXML
    private TextField userText;

    @FXML
    private PasswordField passwordText;

    @FXML
    private Button resetButton;

    @FXML
    private Button loginButton;
    @FXML
    private Button Databasebutton;

    @FXML
    private ImageView image;

    @FXML
    private Line Line1;

    @FXML
    private Line Line2;

    public void init(){
        //Image img = new Image(Main.class.getResourceAsStream("/view/Footballer.png"));
       // image.setImage(img);
        FrequentMethods.hover(loginButton);
        FrequentMethods.hover(resetButton);
        FrequentMethods.hover(Databasebutton);
    }

    @FXML
    void loginAction(ActionEvent event) {
        new Thread(()->{
            String userName = userText.getText();
            userName=FrequentMethods.capitalizeWord(userName);
            String password = passwordText.getText();
            Login loginDTO = new Login();
            loginDTO.setUserName(userName);
            loginDTO.setPassword(password);
            try {
                main.getsocketWrapper().write(loginDTO);
                GetPlayer getPlayer=new GetPlayer();
                getPlayer.setName(userName);
                main.getsocketWrapper().write(getPlayer);
                //main.getNetworkUtil().write(loginDTO);
            } catch (IOException e) {
                e.printStackTrace();
            }}).start();
    }

    @FXML
    void resetAction(ActionEvent event) {
        userText.setText(null);
        passwordText.setText(null);
    }
    @FXML
    public void DatabaseAction(ActionEvent actionEvent) {
        try {
            main.showDatabasePage();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void setMain(Main main) {
        this.main = main;
    }


}
