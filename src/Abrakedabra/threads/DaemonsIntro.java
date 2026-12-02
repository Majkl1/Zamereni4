package Abrakedabra.threads;

public class DaemonsIntro {
    static int number = 0;


    public static void main(String[] args) throws InterruptedException {
        Thread add = new Thread(() -> {
            System.out.println("Starting...");
            add();
        });
        add.setDaemon(true);
        add.start();



        Thread.sleep(5000);
        System.out.println("Main is done");
    }

    static void add(){
        while (number <= 100){
            System.out.println("Progress: " + number + "%");
            number += (int)(Math.random()*5+1);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Progress: 100%");
        System.out.println("Done");
    }
}
