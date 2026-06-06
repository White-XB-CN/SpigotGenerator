module me.xiaobai.spigotgenerator {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.fontawesome5;

    opens me.xiaobai.spigotgenerator to javafx.fxml;
    exports me.xiaobai.spigotgenerator;
}