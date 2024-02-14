module sn.groupeisi.parrainageapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens sn.groupeisi.parrainageapp to javafx.fxml;
    exports sn.groupeisi.parrainageapp;
}