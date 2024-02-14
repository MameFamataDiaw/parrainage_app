package sn.groupeisi.parrainageapp;

import java.sql.ResultSet;

public class UserImpl implements IUser{
    private DBConnexion db = new DBConnexion();
    @Override
    public User seConnecter(String login, String password) {
        String sql = "SELECT * FROM user WHERE email = ? AND password = ?";
        User user = null;
        try{
            //Ouverture de la connexion et preparation de la requette
            db.initPrepar(sql);
            //Passage de valeurs a la requette
            db.getPstm().setString(1, login);
            db.getPstm().setString(2, password);
            //Execution de la requette
            ResultSet rs = db.executeSelect();
            if (rs.next()){
                user = new User();
                user.setLogin(rs.getString("login"));
                user.setPassword(rs.getString("password"));
            }
            //Fermeture de la connexion
            db.closeConnection();
        }catch(Exception e){
            e.printStackTrace();
        }
        return user;
    }


}
