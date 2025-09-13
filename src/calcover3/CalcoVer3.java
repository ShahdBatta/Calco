package calcover3;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalcoVer3 extends Application implements EventHandler<ActionEvent> {

    private TextField txt = new TextField("0");
    private boolean start = true;
    boolean waitingOp = false;
    Stack_c calculations = new Stack_c();
    boolean lastOp = false;
    private Button lastOpBtn = null;
    private boolean startSecondOperand = false;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        // first the buttons 
        Button btn1 = new Button("1");
        Button btn2 = new Button("2");
        Button btn3 = new Button("3");
        Button btn4 = new Button("4");
        Button btn5 = new Button("5");
        Button btn6 = new Button("6");
        Button btn7 = new Button("7");
        Button btn8 = new Button("8");
        Button btn9 = new Button("9");
        Button btn0 = new Button("0");
        Button btnPlus = new Button("+");
        Button btnMinus = new Button("-");
        Button btnSlash = new Button("/");
        Button btnEqual = new Button("=");
        Button btnStar = new Button("*");
        Button btnPercent = new Button("%");
        Button btnDot = new Button(".");
        Button btnC = new Button("c");
        Button btnDel = new Button("<");

        // add them to grid pane 
        GridPane grid = new GridPane();

        grid.add(btn1, 0, 3);
        grid.add(btn2, 1, 3);
        grid.add(btn3, 2, 3);
        grid.add(btn4, 0, 2);
        grid.add(btn5, 1, 2);
        grid.add(btn6, 2, 2);
        grid.add(btn7, 0, 1);
        grid.add(btn8, 1, 1);
        grid.add(btn9, 2, 1);
        grid.add(btn0, 0, 4);
        grid.add(btnPlus, 3, 1);
        grid.add(btnMinus, 3, 2);
        grid.add(btnSlash, 3, 4);
        grid.add(btnEqual, 4, 3);
        grid.add(btnStar, 3, 3);
        grid.add(btnPercent, 4, 2);
        grid.add(btnC, 4, 1);
        grid.add(txt, 0, 0);
        grid.add(btnDot, 2, 4);
        grid.add(btnDel, 4, 4);

        // sizing 
        grid.setPadding(new Insets(0, 25, 25, 25));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        VBox.setVgrow(grid, Priority.ALWAYS);

        btn1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn4.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn5.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn6.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn7.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn8.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn9.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn0.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnDel.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnPlus.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnMinus.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnSlash.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnEqual.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnStar.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnPercent.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnDot.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btnC.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        GridPane.setVgrow(btn1, Priority.ALWAYS);
        GridPane.setHgrow(btn1, Priority.ALWAYS);
        GridPane.setVgrow(btn2, Priority.ALWAYS);
        GridPane.setHgrow(btn2, Priority.ALWAYS);
        GridPane.setVgrow(btn3, Priority.ALWAYS);
        GridPane.setHgrow(btn3, Priority.ALWAYS);
        GridPane.setVgrow(btn4, Priority.ALWAYS);
        GridPane.setHgrow(btn4, Priority.ALWAYS);
        GridPane.setVgrow(btn5, Priority.ALWAYS);
        GridPane.setHgrow(btn5, Priority.ALWAYS);
        GridPane.setVgrow(btn6, Priority.ALWAYS);
        GridPane.setHgrow(btn6, Priority.ALWAYS);
        GridPane.setVgrow(btn7, Priority.ALWAYS);
        GridPane.setHgrow(btn7, Priority.ALWAYS);
        GridPane.setVgrow(btn8, Priority.ALWAYS);
        GridPane.setHgrow(btn8, Priority.ALWAYS);
        GridPane.setVgrow(btn9, Priority.ALWAYS);
        GridPane.setHgrow(btn9, Priority.ALWAYS);
        GridPane.setVgrow(btn0, Priority.ALWAYS);
        GridPane.setHgrow(btn0, Priority.ALWAYS);
        GridPane.setVgrow(btnPlus, Priority.ALWAYS);
        GridPane.setHgrow(btnPlus, Priority.ALWAYS);
        GridPane.setVgrow(btnMinus, Priority.ALWAYS);
        GridPane.setHgrow(btnMinus, Priority.ALWAYS);
        GridPane.setVgrow(btnSlash, Priority.ALWAYS);
        GridPane.setHgrow(btnSlash, Priority.ALWAYS);
        GridPane.setVgrow(btnEqual, Priority.ALWAYS);
        GridPane.setHgrow(btnEqual, Priority.ALWAYS);
        GridPane.setVgrow(btnStar, Priority.ALWAYS);
        GridPane.setHgrow(btnStar, Priority.ALWAYS);
        GridPane.setVgrow(btnPercent, Priority.ALWAYS);
        GridPane.setHgrow(btnPercent, Priority.ALWAYS);
        GridPane.setVgrow(btnDot, Priority.ALWAYS);
        GridPane.setHgrow(btnDot, Priority.ALWAYS);
        GridPane.setVgrow(btnC, Priority.ALWAYS);
        GridPane.setHgrow(btnC, Priority.ALWAYS);
        GridPane.setVgrow(btnDel, Priority.ALWAYS);
        GridPane.setHgrow(btnDel, Priority.ALWAYS);

        GridPane.setColumnSpan(btn0, 2);

        txt.setEditable(false);// this prevents keyboard interfere
        txt.getStyleClass().add("txt");//css styling 

        // the file settings 
        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("File");
        MenuItem aboutItem = new MenuItem("About");
        MenuItem closeItem = new MenuItem("Close");
        fileMenu.getItems().addAll(aboutItem, closeItem);
        menuBar.getMenus().add(fileMenu);

        //css styling -class
        fileMenu.getStyleClass().add("menu");

        aboutItem.getStyleClass().add("menu-item");

        closeItem.getStyleClass().add("menu-item");

        btnEqual.setId("special-buttons");
        btnC.setId("special-buttons");
        btnDel.setId("special-buttons");

        // method (showAboutWindow )  
        aboutItem.setOnAction(e -> AboutWindow(primaryStage));
        closeItem.setOnAction(e -> primaryStage.close());

        // method (handle) 
        btn1.setOnAction(this);
        btn2.setOnAction(this);
        btn3.setOnAction(this);
        btn4.setOnAction(this);
        btn5.setOnAction(this);
        btn6.setOnAction(this);
        btn7.setOnAction(this);
        btn8.setOnAction(this);
        btn9.setOnAction(this);
        btn0.setOnAction(this);
        btnStar.setOnAction(this);
        btnSlash.setOnAction(this);
        btnPlus.setOnAction(this);
        btnPercent.setOnAction(this);
        btnMinus.setOnAction(this);
        btnEqual.setOnAction(this);
        btnC.setOnAction(this);
        btnDot.setOnAction(this);
        btnDel.setOnAction(this);

        // add them to the main pane (vbox)
        VBox root = new VBox(menuBar, txt, grid);
        root.setSpacing(10);
        root.setMargin(txt, new Insets(10, 25, 0, 25));
        Scene scene = new Scene(root, 350, 370);

        // css styling - class
        root.getStyleClass().add("root");
        scene.getStylesheets().add(getClass().getResource("calco.css").toExternalForm());

        // the main stage (the big one )
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();

    }// end of main 

    private void AboutWindow(Stage parentStage) {
        // i did it to open a new stage not scene cus it fits more :)
        Stage babyStage = new Stage();
        VBox aboutRoot = new VBox(10);
        aboutRoot.setAlignment(Pos.CENTER);
        aboutRoot.setPadding(new Insets(20));

        Label info = new Label("Calco \n @2025 shahd batta ;)  \n All rights reserved.\n Version 3");

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> babyStage.close());

        aboutRoot.getChildren().addAll(info, backButton);
        Scene aboutScene = new Scene(aboutRoot, 300, 300);

        info.getStyleClass().add("about-label");
        aboutRoot.getStyleClass().add("about-root");
        backButton.getStyleClass().add("button");
        aboutScene.getStylesheets().add(getClass().getResource("calco.css").toExternalForm());

        babyStage.setScene(aboutScene);
        babyStage.setTitle("About Calculator");
        babyStage.initOwner(parentStage);
        babyStage.show();
    }

    @Override
    public void handle(ActionEvent actionEvent) {

        if(actionEvent.getSource() instanceof Button){ // source is  btn or not

            Button btn = (Button) actionEvent.getSource();

            switch (btn.getText()){

                case "+":
                case "-":
                case "*":
                case "/":
                case "%":
                    if (lastOpBtn != null) {
                        lastOpBtn.getStyleClass().remove("highlighted-operator");
                    }
                    btn.getStyleClass().add("highlighted-operator");
                    lastOpBtn = btn;
                    if (!waitingOp){
                        calculations.push(txt.getText());
                        calculations.push(btn.getText());
                        waitingOp = true;
                        startSecondOperand = true;
                    }

                    else{
                        calculations.push(txt.getText());
                        calculations.calc();
                        calculations.push(btn.getText());
                        startSecondOperand = true;
                    }
                    
                    break;

                case "c":

                    txt.clear();
                    waitingOp = false;
                    calculations.clear();
                    if (lastOpBtn != null) {
                        lastOpBtn.getStyleClass().remove("highlighted-operator");
                        lastOpBtn = null;
                    }
                    break;

                case "=":

                    lastOp = true;
                    waitingOp = false;
                    calculations.push(txt.getText());
                    txt.setText(Double.toString(calculations.calc()));
                    calculations.clear();
                    if (lastOpBtn != null) {
                        lastOpBtn.getStyleClass().remove("highlighted-operator");
                        lastOpBtn = null;
                    }
                    break;
                case "<":
                    if (lastOp || txt.getText().isEmpty()) {
                        txt.clear();
                        calculations.clear();
                        lastOp = false;
                        waitingOp = false;
                    } else {
                        String current = txt.getText();
                        if (!current.isEmpty()) {
                            txt.setText(current.substring(0, current.length() - 1));
                        }
                    }
                    break;
                    
                default:

                    String op;
                    if (txt.getText().equals("0") || txt.getText().equals("") || lastOp || startSecondOperand) {
                        op = "";
                        lastOp = false;
                        startSecondOperand = false;
                    }else op = txt.getText();

                    op += btn.getText();
                    txt.setText(op);
                    if (lastOpBtn != null) {
                        lastOpBtn.getStyleClass().remove("highlighted-operator");
                        lastOpBtn = null;
                    }
                    if (calculations.isFull()){
                        calculations.setOp2(op);
                    }

                    break;
            }
        }
    }
}
