package Abrakedabra.threads.practise;

import com.formdev.flatlaf.IntelliJTheme;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileAppending {


    //1 vlakno čeká napříkaz stop od uživatele
    //druhe konstantně píše náhodné číslo kazdých 0,5 s
    //nejdříve soubor vytvořím
    public static void main(String[] args) {

        System.out.println("Starting gen-file");
        Thread writer = new Thread(() -> {
            try {
                PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("output.txt")));
                for (;;){
                    pw.println(Math.random()*1000);
                    Thread.sleep(500);
                }
            } catch (IOException | InterruptedException e) {
                System.err.println("PrintThread died :(");
            }
        });

        writer.setDaemon(true);
        writer.start();

        Scanner sc = new Scanner(System.in);
        while (!sc.nextLine().trim().equalsIgnoreCase("stop")){
            System.out.println("Wrong command");
        }
        System.out.println("happy ending :)");
    }

}
