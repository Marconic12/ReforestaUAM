module ni.edu.uam.reforestauam {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ni.edu.uam.reforestauam to javafx.fxml;
    opens ni.edu.uam.reforestauam.controller to javafx.fxml;
    opens ni.edu.uam.reforestauam.model to javafx.base;

    exports ni.edu.uam.reforestauam;
}