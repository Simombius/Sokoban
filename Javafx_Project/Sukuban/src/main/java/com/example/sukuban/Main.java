package com.example.sukuban;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.paint.*;


public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        Pane root = new Pane();
        Canvas canvas = new Canvas();
        canvas.setWidth(1024);
        canvas.setHeight(640);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // GridCanvas brauchst du gar nicht ein Canvas reicht vollkommen
//        GridPane grid = new GridPane();
//        grid.setHgap(16);
//        grid.setVgap(10);
//        grid.setPrefSize(1024, 640);

        //Field Array
        //Field[][] Feld = new Field[10][16];
        // So wie du durch das Feld iterierst, hast du Feld[Breite][Höhe], da musst du dich einmal entscheiden
        Field[][] Feld = new Field[16][10];
        for (int i = 0; i < Feld.length; i++) {
            for (int j = 0; j < Feld[i].length; j++) {
                Wall wall = new Wall();
                Feld[i][j] = wall;
//                grid.add(new ImageView(wall.getImage()), i, j);
                wall.draw(gc, i, j);
            }
        }


//        root.getChildren().add(grid);
        root.getChildren().add(canvas);

        // Scene
        Scene scene = new Scene(root, 1024, 640);
        stage.setTitle("Sokoban");
        stage.setScene(scene);
        //hab dir die Stage mal irresizable gesetzt, dann ist dein Fenster immer in der richtigen Größe
        stage.setResizable(false);
        stage.show();

    }
}
