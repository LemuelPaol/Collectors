module com.ifantastici2 {
    requires transitive javafx.graphics;
    
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.ifantastici2.collectors to javafx.fxml;
    opens com.ifantastici2.collectors.controller to javafx.fxml;
    opens com.ifantastici2.collectors.domain to javafx.base;

    exports com.ifantastici2.collectors;
    exports com.ifantastici2.collectors.controller to javafx.fxml;
    exports com.ifantastici2.collectors.domain to javafx.fxml;
}