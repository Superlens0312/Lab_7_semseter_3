/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animation_demo;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.PathTransition;
import javafx.animation.PathTransition.OrientationType;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

/**
 *
 * @author 2488638
 */
public class Animation_Demo extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Circle ben = new Circle(50,50,50);
        ben.setFill(Color.LIGHTGREEN);

        Path path = new Path();
        path.getElements().add (new MoveTo (50, 50));       
        // Draw to (950, 50)
        path.getElements().add(new LineTo(950, 50));
        // Draw to (950, 950)
        path.getElements().add(new LineTo(950, 950));
        // Draw to (50, 950)
        path.getElements().add(new LineTo(50, 950));

     // Closes the rectangle by returning to the starting point
        path.getElements().add(new LineTo(50, 50));


        PathTransition pathTransition = new PathTransition();
        pathTransition.setDuration(Duration.millis(10000));
        pathTransition.setNode(ben);
        pathTransition.setPath(path);
        pathTransition.setOrientation(OrientationType.ORTHOGONAL_TO_TANGENT);
        pathTransition.setCycleCount(1);
        pathTransition.setAutoReverse(false);

        Circle yuta = new Circle(500,500,50);
        yuta.setStroke(Color.BLACK);
        yuta.setStrokeWidth(2);
        yuta.setFill(Color.GOLD);  
        
        FadeTransition FT = new FadeTransition(Duration.millis(1560), yuta);
        FT.setFromValue(1.0);
        FT.setToValue(0); //if 0, fully transparent
        FT.setCycleCount(2);
        FT.setAutoReverse(true);
         
        ScaleTransition ST = new ScaleTransition(Duration.millis(1700),yuta);
        ST.setFromX(1); //set the start scale value of the property FromX
        ST.setFromY(1); //set the start scale value (of type double)
        ST.setToX(2.0); //set the end scale value of the property ToX
        ST.setToY(1.5); //set the end scale value of the property ToY
        ST.setCycleCount(1); //how many times this animation occurs
        ST.setAutoReverse(true);
       
        RotateTransition RT = new
        RotateTransition(Duration.millis(1000), yuta);
        RT.setFromAngle(0);
        RT.setToAngle(180);
        RT.setCycleCount(2);
        
        TranslateTransition TT = new TranslateTransition(new Duration(1400), yuta);
        TT.setByY(-200);
        TT.setCycleCount(2);
        TT.setAutoReverse(true);
               
        SequentialTransition seq = new
        SequentialTransition(FT,ST,RT,TT);
        
        
        ParallelTransition para = new ParallelTransition(pathTransition,seq);
        
        
        Button start = new Button("Start");
        
        Button reset = new Button("Reset");
        
        Button exit = new Button("Exit");
        
        HBox hb = new HBox(10,start,reset,exit);
        hb.setAlignment(Pos.BOTTOM_CENTER);    
        hb.setBorder(Border.stroke(Color.BLACK));
        
       BorderPane borderPane = new BorderPane();
       borderPane.setCenter(new Pane(ben, yuta)); // your animation pane goes center
       borderPane.setBottom(hb);
        
        start.setOnAction(e -> {
            para.playFrom(Duration.ZERO);
        });
        
        reset.setOnAction(e -> {
            para.jumpTo(Duration.ZERO);
        });
        
        exit.setOnAction(e -> {
            para.pause();
        });
        
        
        Scene scene = new Scene(borderPane,1000,1000);   
        stage.setScene(scene);
        stage.setTitle("Animation demo");
        stage.show();
    }
    
}
