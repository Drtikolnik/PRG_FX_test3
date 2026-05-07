package com.example.prg_fx_test3_minisudoku;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class HelloController {

    @FXML
    private GridPane grid1;

    @FXML
    private Button kontrolujRadky;
    @FXML
    private Button kontrolujSloupce;
    @FXML
    private Button kontrolujBloky;
    @FXML
    private Button kontrolujvse;
    @FXML
    private Button reset;

    private Pole[][] policka = new Pole[4][4];
    private int[][] znaky = new int[4][4];


    @FXML
    public void displayFields() {
        int id = 0;

        for(int row = 0; row < 4; row++){
            for(int col = 0; col < 4; col++){
                Pole policko = new Pole(id);
                policko.setMinSize(150,150);
                policko.setMaxSize(150,150);
                policko.setPrefSize(150,150);
                policko.setAlignment(Pos.CENTER);

                id++;
                policka[row][col] = policko;
                grid1.add(policko, col, row);
            }
        }

    }

    @FXML
    public void nacteniZnaku(){
        for(int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                String text = policka[row][col].getText().trim();

                if(text == null || text.isEmpty()) {
                    text = "0";
                }

                if (text.equals("*")) {
                    text = "1";
                }
                if (text.equals("-")) {
                    text = "2";
                }
                if (text.equals("/")) {
                    text = "3";
                }
                if (text.equals(":")) {
                    text = "4";
                }

                znaky[row][col] = Integer.parseInt(text);

            }
        }
    }

    @FXML
    public boolean jeSpravne(int[] znaky, boolean jeZadani) {
        nacteniZnaku();

        boolean[] videno = new boolean[5];

        for (int znak : znaky) {
            if (znak == 0) {
                if(jeZadani){
                    continue;
                }else{
                    return false;
                }
            }

            //if(znak!=1 || znak!=2 || znak!=3 || znak!=4) {
            //    return false;
            //}



            if (videno[znak]) {
                return false;
            }

            videno[znak] = true;
        }
        return true;
    }

    @FXML
    public boolean jeRadekSpravne(boolean jeZadani) { //radky
        nacteniZnaku();

        for(int row = 0; row < 4; row++) {
            int[] radek = new int[4];
            for(int col = 0; col < 4; col++) {
                radek[col] = znaky[row][col];
            }

            if (!jeSpravne(radek, jeZadani)) {
                System.out.println("Chyba v řádku číslo: " +(row + 1));
                return false;
            }else{
                System.out.println("Řádky vpořádku");
            }

        }
        return true;
    }

    @FXML
    public boolean jeSloupecSpravne(boolean jeZadani) { //sloupce
        nacteniZnaku();

        for (int col = 0; col < 4; col++) {
            int[] sloupec = new int[4];
            for (int row = 0; row < 4; row++) {
                sloupec[row] = znaky[row][col];
            }

            if (!jeSpravne(sloupec, jeZadani)) {
                System.out.println("Chyba ve sloupci číslo: " + (col + 1));
                return false;
            }else{
                System.out.println("Sloupce vpořádku");
            }
        }
        return true;
    }

    @FXML
    public boolean jeBlokSpravne(boolean jeZadani) { // bloky
        //bloky
        for(int startRow = 0; startRow < 4; startRow += 2) {
            int[] blok = new int[4];
            for(int startCol = 0; startCol < 4; startCol += 2) {

                int pozice = 0;
                for (int row = 0; row < 2; row++) {
                    for (int col = 0; col < 2; col++) {
                        blok[pozice] = znaky[startRow + row][startCol + col];
                        pozice++;

                    }
                }

                if (!jeSpravne(blok, jeZadani)) {
                    System.out.println("Chyba v bloku na řádku číslo: " +(startRow + 1)+ ", a ve sloupci číslo: " +(startRow + 1));
                    return false;
                }else{
                    System.out.println("Bloky vpořádku");
                }
            }
        }
        return true;
    }

    @FXML
    public boolean jeVseSpravne(boolean jeZadani) { // vse
        if(!jeRadekSpravne(jeZadani)){
            return false;
        }
        if(!jeSloupecSpravne(jeZadani)){
            return false;
        }
        if(!jeBlokSpravne(jeZadani)){
            return false;
        }
        return true;
    }

    @FXML
    public void onKontrolaRadek() {
        boolean jeZadani = false;
        jeRadekSpravne(jeZadani);
    }

    @FXML
    public void onKontrolaSloupcu() {
        boolean jeZadani = false;
        jeSloupecSpravne(jeZadani);
    }

    @FXML
    public void onKontrolaBloku() {
        boolean jeZadani = false;
        jeBlokSpravne(jeZadani);
    }

    @FXML
    public void onKontrolaVse() {
        boolean jeZadani = false;
        jeVseSpravne(jeZadani);
    }




    @FXML
    public void OnVymazatPokus() {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if(!policka[row][col].isDisabled()) {
                    policka[row][col].clear();
                }


            }
        }

    }

    @FXML
    public void displayZadani() {
        policka[0][0].setText("*");
        policka[0][0].setDisable(true);

        policka[0][3].setText(":");
        policka[0][3].setDisable(true);

        policka[1][1].setText(":");
        policka[1][1].setDisable(true);

        policka[1][2].setText("*");
        policka[1][2].setDisable(true);

        policka[2][1].setText("*");
        policka[2][1].setDisable(true);

        policka[2][3].setText("-");
        policka[2][3].setDisable(true);

        policka[3][0].setText(":");
        policka[3][0].setDisable(true);

        policka[3][2].setText("/");
        policka[3][2].setDisable(true);

        policka[3][3].setText("*");
        policka[3][3].setDisable(true);
    }













    public void initialize(){
        displayFields();
        displayZadani();
    }


}
