import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ExecutorServceTest3 {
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
        //no size limit, if threads are available it will create new thread, if not it will reuse the existing thread, after 60 second of idleness it will kills thread
        ExecutorService executorService = Executors.newCachedThreadPool();

        for(int i =0;i<10;i++){
            executorService.execute(new Task());
        }
        System.out.println(" Thread Name: "+ Thread.currentThread().getName());


        //schehduled thread pool, it will create new thread after every 2 second, if threads are available it will reuse the existing thread
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(5);
        //task to run after 10 second delay
        scheduledExecutorService.schedule(new Task(),10,TimeUnit.SECONDS);

        //task to run repeatedely every 10 seconds after initial delay of 5 seconds
        scheduledExecutorService.scheduleAtFixedRate(new Task(),5,10,TimeUnit.SECONDS);

        //task to run repeatdly 10 seconds after previous task completes
        scheduledExecutorService.scheduleWithFixedDelay(new Task(),5,10,TimeUnit.SECONDS);

        scheduledExecutorService.execute(new CPUIntensiveTask());


         //when we have to run the task sequentially in a single thread, we can use singleThreadExecutor, it will create new thread if not available, if available it will reuse the existing thread
        ExecutorService singleThreadExecutor = Executors.newSingleThreadScheduledExecutor();
       
    }
}
