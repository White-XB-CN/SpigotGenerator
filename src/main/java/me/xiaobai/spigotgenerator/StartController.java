package me.xiaobai.spigotgenerator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StartController {

    @FXML private Button newProjectBtn;
    @FXML private Button openProjectBtn;
    @FXML private VBox guideCard;
    @FXML private VBox settingsCard;
    @FXML private VBox templatesCard;
    @FXML private VBox aboutCard;
    @FXML private Button closeBtn;
    @FXML private Button minimizeBtn;
    @FXML private Button maximizeBtn;

    private Stage stage;

    @FXML
    private void initialize() {
        newProjectBtn.setOnAction(e -> onNewProject());
        openProjectBtn.setOnAction(e -> onOpenProject());

        guideCard.setOnMouseClicked(e -> onGuide());
        settingsCard.setOnMouseClicked(e -> onSettings());
        templatesCard.setOnMouseClicked(e -> onTemplates());
        aboutCard.setOnMouseClicked(e -> onAbout());
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void handleClose() {
        if (stage != null) stage.close();
    }

    @FXML
    private void handleMinimize() {
        if (stage != null) stage.setIconified(true);
    }

    @FXML
    private void handleMaximize() {
        if (stage != null) stage.setMaximized(!stage.isMaximized());
    }

    private void onNewProject() {
        showInfo("新建插件项目向导", "即将打开积木编辑器，请填写项目基本信息。");
    }

    private void onOpenProject() {
        showInfo("打开已有项目", "请选择 .blockly 项目文件或插件源码目录。");
    }

    public void onGuide() {
        showInfo("使用向导", "内置积木教程和 Spigot 1.8.8 API 参考。");
    }

    public void onSettings() {
        showInfo("偏好设置", "代码生成选项、积木外观主题、Spigot 路径。");
    }

    public void onTemplates() {
        showInfo("内置模板库", "快速创建基础监听器、自定义指令等预制模板。");
    }

    public void onAbout() {
        showInfo("关于", "Spigot 插件工坊 v1.0.0\n基于 Blockly + FreeMarker\n专为 Spigot 1.8.8 设计");
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}