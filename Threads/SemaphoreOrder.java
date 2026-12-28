import java.util.concurrent.Semaphore;

public class SemaphoreOrder {
    public static void main(String... args){
        Semaphore first = new Semaphore(1);
        Semaphore second = new Semaphore(0);
        Semaphore third = new Semaphore(0);

        new Thread(()->print("A",first,second)).start();
         new Thread(()->print("B",second,third)).start();
          new Thread(()->print("C",third,first)).start();
    }

    static void print(String text,Semaphore current, Semaphore next){
        try{
            for(int i=0;i<5;i++){
                current.acquire();
                System.out.println(text);
                next.release();
            }

        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
    
}
