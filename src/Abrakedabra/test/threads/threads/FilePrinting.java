package Abrakedabra.test.threads.threads;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class FilePrinting {
    static int sleep = 4000;
    static int origin = -20;
    static int bound = 20;

    public static void main(String[] args) {


        Thread writer = new Thread(() -> {
            try {
                int count = 0;
                for (;;){
                    count++;
                    String name = "data" + count + ".txt";
                    PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(name)));
                    for (int i = 0; i < 20; i++) {
                        Random r = new Random();
                        pw.println(r.nextInt(origin, bound));
                    }
                    pw.close();
                    Thread.sleep(sleep);
                }

            } catch (IOException | InterruptedException e) {
                System.err.println("PrintThread died :(");
            }
        });

        writer.setDaemon(true);
        writer.start();

        Scanner sc = new Scanner(System.in);
        String input = "";
        while (!input.trim().equalsIgnoreCase("exit")){
            input = sc.nextLine();
            String[] parts = input.split(" ");
            if (input.equals("fast")){
                System.out.println("Píšu rychle");
                sleep = 2000;
            } else if (input.equals("slow")) {
                System.out.println("Píšu pomalu");
                sleep = 8000;
            } else if (parts[0].equals("inter")) {
                System.out.println("Změnil jsem rozmezí");
                origin = Integer.parseInt(parts[1]);
                bound = Integer.parseInt(parts[2]);
            } else if (!input.equals("exit")){
                System.out.println("Wrong command");
            }
        }


    }
}
