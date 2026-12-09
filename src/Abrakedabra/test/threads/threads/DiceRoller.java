package Abrakedabra.test.threads.threads;

import java.util.ArrayList;
import java.util.Random;

public class DiceRoller {
    public static final int SIM_DURATION = 15;
    public static ArrayList<Integer> rolls1 = new ArrayList<>();
    public static ArrayList<Integer> rolls2 = new ArrayList<>();

    public static void main(String[] args) {

        Thread dice = new Thread(() -> roll());
        Thread stats = new Thread(() -> {
            synchronized (rolls1){
                synchronized (rolls2){
                    for (;;){
                        int six = 0;
                        int same = 0;
                        for (int i = 0; i < rolls1.size(); i++) {
                            if (rolls1.get(i) == 6 || rolls2.get(i) == 6){
                                six +=1;
                            }
                            if (rolls1.get(i).equals(rolls2.get(i))){
                                same += 1;
                            }
                        }
                        System.out.println("Hody celkem: " + (rolls1.size() + rolls2.size()));
                        System.out.println("6 padla: " + six);
                        System.out.println("Stejné hody padly: " + same);
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            System.out.println("stats  selhal");
                        }
                    }
                }
            }
        });

        stats.setDaemon(true);

        dice.start();
        stats.start();

        try {
            dice.join();
        } catch (InterruptedException e) {
            System.out.println("Join dice se nepovedl");
        }

    }

    public static void roll(){
        int totalDuration = (SIM_DURATION*1000)/500;
        for (int i = 0; i < totalDuration; i++) {
            Random r = new Random();
            rolls1.add(r.nextInt(1, 7));
            rolls2.add(r.nextInt(1, 7));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.err.println("roll died");
            }
        }
    }
}
