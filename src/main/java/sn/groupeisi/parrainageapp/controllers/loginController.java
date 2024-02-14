package sn.groupeisi.parrainageapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import sn.groupeisi.parrainageapp.tools.Notification;
import sn.groupeisi.parrainageapp.tools.Outils;

public class loginController {
    private IUser userDao = new UserImpl();
    @FXML
    private TextField emailTfd;

    @FXML
    private PasswordField passwordTfd;

    @FXML
    private Button saveBtn;

    @FXML
    void login(ActionEvent event) {
        String login = emailTfd.getText();
        String password = passwordTfd.getText();
        if (login.isEmpty() || password.isEmpty())
            Notification.NotifError("Erreur","Tous les champs sont obligatoires !");
        else {
            User u = userDao.seConnecter(login, password);
            if(u != null){
                try{
                    Notification.NotifSuccess("Succes","Connexion reussie !");
                    Outils.load(event,"Gestion des utilisateurs", "/Fxml/users.fxml");
                }catch(Exception e){
                    e.printStackTrace();
                }
            }else{
                Notification.NotifError("Erreur","Email et/ou mot de passe incorrects !");
            }
        }

    }
}
