package Abrakedabra.threads;

import javax.swing.*;

public class Countdown {
    static final String SECRET = "klic";
    static String userInput = "";
    static boolean isDone = false;

    public static void main(String[] args) {
        System.out.println("Countdown example: ");
        Thread input = new Thread(() -> {
            userInput = JOptionPane.showInputDialog("Zadej heslo:");
            isDone = true;
        });
        input.setDaemon(true);
        input.start();

        for (int i = 0; i < 10; i++) {
            System.out.println(10 - i + " seconds remaining...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (isDone){
                break;
            }
        }

        input.interrupt();
        System.out.println("Password ok? " + userInput.equals(SECRET));
        System.out.println("done");
    }

}
