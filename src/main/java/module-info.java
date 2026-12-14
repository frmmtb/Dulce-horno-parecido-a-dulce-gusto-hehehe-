module cl.duoc.dulcehorno {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens cl.duoc.dulcehorno to javafx.fxml;
    opens cl.duoc.dulcehorno.controller to javafx.fxml;
    opens cl.duoc.dulcehorno.model to javafx.base;
    exports cl.duoc.dulcehorno;
}
