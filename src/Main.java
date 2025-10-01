import java.util.Random;

public class Main {
    public static void main(String[] args){
        Random ran = new Random();
        WhoWins w = new WhoWins();

        Thread chicken = new Thread(()->{
            for(int i=0;i<7;i++){
                System.out.println("Курица");
                w.who = "Курица";
                try{
                    Thread.sleep(100);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
        });
        Thread egg = new Thread(()->{
            for(int i=0;i<7;i++){
                System.out.println("Яйцо");
                w.who = "Яйцо";
                try{
                    Thread.sleep(100);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
        });
        chicken.setPriority(ran.nextInt(1, 11));
        egg.setPriority(ran.nextInt(1, 11));
        try{
            chicken.start();
            egg.start();
            chicken.join();
            egg.join();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("\n\nПобедитель: "+w.who+"!");
    }

    static class WhoWins{
        String who;
    }
}