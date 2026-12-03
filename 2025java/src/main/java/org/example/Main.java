package org.example;

import javax.swing.*;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static final String INPUT_TXT = "/Day9input.txt";
    public static final String EX_TXT = "/Day9ex.txt";

    public static void main(String[] args) {
        //Day10 day = new Day10();
   //     try {

            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    Day9 day9 = new Day9();
                    try {
                        day9.executeSecond(EX_TXT);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                }
            });
//            day.executeFirst(INPUT_TXT);
//            day.executeFirst(EX_TXT);
           // day.executeFirst(EX_TXT);
//            day.executeSecond(INPUT_TXT);
//            day.executeSecond(EX_TXT);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
    }
}