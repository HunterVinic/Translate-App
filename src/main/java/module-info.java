module com.example.finalss {
    requires javafx.controls;
    requires javafx.fxml;
    requires json.simple;
    requires okhttp3;
    requires com.google.gson;
    requires retrofit2;


    opens com.example.finalss to javafx.fxml;
    exports com.example.finalss;
}