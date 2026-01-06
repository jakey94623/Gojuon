package com.nihon.kana;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.List;
import java.util.Random;

/**
 * JavaFX 應用程式 - 顯示隨機日本50音的浮動視窗
 * 每10分鐘自動更換一個新的假名
 */
public class KanaFlashcardApp extends Application {

    private Label kanaLabel;
    private Label romajiLabel;
    private Label typeLabel;
    private KanaData kanaData;
    private Random random;
    private double xOffset = 0;
    private double yOffset = 0;
    private KanaData.KanaType currentType = KanaData.KanaType.ALL;
    private List<KanaData.KanaItem> currentKanaList;
    private Timeline autoChangeTimeline;

    @Override
    public void start(Stage primaryStage) {
        kanaData = new KanaData();
        random = new Random();

        // 建立類型標籤
        typeLabel = new Label();
        typeLabel.setFont(Font.font("Microsoft YaHei UI", FontWeight.NORMAL, 14));
        typeLabel.setTextFill(Color.LIGHTGRAY);
        typeLabel.setAlignment(Pos.CENTER);

        // 建立顯示假名的標籤
        kanaLabel = new Label();
        kanaLabel.setFont(Font.font("Microsoft YaHei UI", FontWeight.BOLD, 80));
        kanaLabel.setTextFill(Color.WHITE);
        kanaLabel.setAlignment(Pos.CENTER);

        // 建立顯示羅馬拼音的標籤
        romajiLabel = new Label();
        romajiLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 24));
        romajiLabel.setTextFill(Color.LIGHTBLUE);
        romajiLabel.setAlignment(Pos.CENTER);

        // 點擊假名或羅馬拼音可以手動切換
        kanaLabel.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                updateKana();
            }
        });

        romajiLabel.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                updateKana();
            }
        });

        // 建立切換按鈕容器
        HBox buttonBox = createButtonBox();

        // 建立主容器
        VBox mainContent = new VBox(10);
        mainContent.setAlignment(Pos.CENTER);
        mainContent.getChildren().addAll(typeLabel, kanaLabel, romajiLabel, buttonBox);
        mainContent.setStyle("-fx-background-color: rgba(0, 0, 0, 0.85); " +
                           "-fx-background-radius: 15; " +
                           "-fx-padding: 20;");

        // 顯示第一個隨機假名
        updateKanaList();
        updateKana();

        // 建立場景
        Scene scene = new Scene(mainContent, 350, 320);
        scene.setFill(Color.TRANSPARENT);

        // 設定視窗屬性
        primaryStage.initStyle(StageStyle.TRANSPARENT);
        primaryStage.setAlwaysOnTop(true);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Kana Flashcard");

        // 讓視窗可以拖曳 (只在主內容區域)
        mainContent.setOnMousePressed(event -> {
            // 只有在不是按鈕的區域才能拖曳
            if (!(event.getTarget() instanceof Button)) {
                xOffset = event.getSceneX();
                yOffset = event.getSceneY();
            }
        });

        mainContent.setOnMouseDragged(event -> {
            if (!(event.getTarget() instanceof Button)) {
                primaryStage.setX(event.getScreenX() - xOffset);
                primaryStage.setY(event.getScreenY() - yOffset);
            }
        });

        // 設定定時器,每10分鐘更換假名
        autoChangeTimeline = new Timeline(new KeyFrame(Duration.minutes(10), event -> {
            updateKana();
        }));
        autoChangeTimeline.setCycleCount(Timeline.INDEFINITE);
        autoChangeTimeline.play();

        primaryStage.show();
    }

    /**
     * 建立切換按鈕列
     */
    private HBox createButtonBox() {
        HBox buttonBox = new HBox(5);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        // 建立切換按鈕
        Button btnAll = createTypeButton("全部", KanaData.KanaType.ALL);
        Button btnHiraBasic = createTypeButton("平清", KanaData.KanaType.HIRAGANA_BASIC);
        Button btnHiraDaku = createTypeButton("平濁", KanaData.KanaType.HIRAGANA_DAKUTEN);
        Button btnKataBasic = createTypeButton("片清", KanaData.KanaType.KATAKANA_BASIC);
        Button btnKataDaku = createTypeButton("片濁", KanaData.KanaType.KATAKANA_DAKUTEN);
        Button btnClose = createCloseButton();

        buttonBox.getChildren().addAll(btnAll, btnHiraBasic, btnHiraDaku, btnKataBasic, btnKataDaku, btnClose);

        return buttonBox;
    }

    /**
     * 建立類型切換按鈕
     */
    private Button createTypeButton(String text, KanaData.KanaType type) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: rgba(70, 130, 180, 0.8); " +
                       "-fx-text-fill: white; " +
                       "-fx-font-size: 12px; " +
                       "-fx-padding: 5 10 5 10; " +
                       "-fx-background-radius: 5; " +
                       "-fx-cursor: hand;");

        // 滑鼠懸停效果
        button.setOnMouseEntered(e ->
            button.setStyle("-fx-background-color: rgba(100, 160, 210, 0.9); " +
                          "-fx-text-fill: white; " +
                          "-fx-font-size: 12px; " +
                          "-fx-padding: 5 10 5 10; " +
                          "-fx-background-radius: 5; " +
                          "-fx-cursor: hand;"));

        button.setOnMouseExited(e ->
            button.setStyle("-fx-background-color: rgba(70, 130, 180, 0.8); " +
                          "-fx-text-fill: white; " +
                          "-fx-font-size: 12px; " +
                          "-fx-padding: 5 10 5 10; " +
                          "-fx-background-radius: 5; " +
                          "-fx-cursor: hand;"));

        button.setOnAction(e -> {
            currentType = type;
            updateKanaList();
            updateKana();
        });

        return button;
    }

    /**
     * 建立關閉按鈕
     */
    private Button createCloseButton() {
        Button button = new Button("✕");
        button.setStyle("-fx-background-color: rgba(220, 53, 69, 0.8); " +
                       "-fx-text-fill: white; " +
                       "-fx-font-size: 14px; " +
                       "-fx-font-weight: bold; " +
                       "-fx-padding: 5 10 5 10; " +
                       "-fx-background-radius: 5; " +
                       "-fx-cursor: hand;");

        button.setOnMouseEntered(e ->
            button.setStyle("-fx-background-color: rgba(255, 83, 99, 0.9); " +
                          "-fx-text-fill: white; " +
                          "-fx-font-size: 14px; " +
                          "-fx-font-weight: bold; " +
                          "-fx-padding: 5 10 5 10; " +
                          "-fx-background-radius: 5; " +
                          "-fx-cursor: hand;"));

        button.setOnMouseExited(e ->
            button.setStyle("-fx-background-color: rgba(220, 53, 69, 0.8); " +
                          "-fx-text-fill: white; " +
                          "-fx-font-size: 14px; " +
                          "-fx-font-weight: bold; " +
                          "-fx-padding: 5 10 5 10; " +
                          "-fx-background-radius: 5; " +
                          "-fx-cursor: hand;"));

        button.setOnAction(e -> Platform.exit());

        return button;
    }

    /**
     * 更新假名列表
     */
    private void updateKanaList() {
        currentKanaList = kanaData.getKanaByType(currentType);
        typeLabel.setText(currentType.getDisplayName());
    }

    /**
     * 更新顯示的假名
     */
    private void updateKana() {
        if (currentKanaList == null || currentKanaList.isEmpty()) {
            return;
        }

        KanaData.KanaItem randomItem = currentKanaList.get(random.nextInt(currentKanaList.size()));
        kanaLabel.setText(randomItem.getKana());
        romajiLabel.setText(randomItem.getRomaji());
    }

    public static void main(String[] args) {
        launch(args);
    }
}

