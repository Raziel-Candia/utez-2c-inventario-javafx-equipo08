module com.example.crud_invetariodeproductos {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.crud_invetariodeproductos to javafx.fxml;
    exports com.example.crud_invetariodeproductos;
}