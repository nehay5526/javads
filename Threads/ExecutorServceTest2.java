import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServceTest2 {
     static class Task implements Runnable{
        @Override 
        public void run(){
            System.out.println("Thread Name: "+Thread.currentThread().getName());
        }
    }
    static class CPUIntensiveTask implements Runnable{
        @Override 
        public void run(){
            System.out.println("Thread Name CPU Intensive: "+Thread.currentThread().getName());
        }
    }
    public static void main(String... args){
        //for IO intersive task db call,network call or for which application call some external program
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for(int i =0;i<10;i++){
            executorService.execute(new Task());
        }
        System.out.println(" Thread Name: "+ Thread.currentThread().getName());


        //for cpu intensive tasks use newFixedThreadPool ; algorithms, cryptohash, password encoder
        int coreCount = Runtime.getRuntime().availableProcessors();
        ExecutorService executorService1 = Executors.newFixedThreadPool(coreCount);
        executorService1.execute(new CPUIntensiveTask());
    }
}
