module com.example.prg_fx_test3_minisudoku {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.prg_fx_test3_minisudoku to javafx.fxml;
    exports com.example.prg_fx_test3_minisudoku;
}