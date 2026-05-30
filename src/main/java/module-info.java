module com.example.bisnar {
    // Requires standard Java FX modules
    requires javafx.controls;
    requires javafx.fxml;

// Add this line to fix the error:
    requires java.sql;

// Allows JavaFX to see your controller classes
    opens com.example.bisnar to javafx.fxml;

// Exports your main package
    exports com.example.bisnar;
}
