import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

class  ProducerCosumerUsingBlockingQueue{

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
        AtomicInteger count = new AtomicInteger(0);
        final Runnable producer = () -> {
            while(true){
                try {
                    int n = count.incrementAndGet();
                    if(n>100){
                        break;
                    }
                    queue.put(n);
                    System.out.println(Thread.currentThread().getName()+" produced " +n);
                    Thread.sleep(200);
                   
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        new Thread(producer,"prodcuer 1").start();
        new Thread(producer,"producer 2").start();

        final Runnable consumer = () -> {
            while(true){
                try {
                   int n = queue.take();
                   System.out.println(Thread.currentThread().getName()+" consumed " +n);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        new Thread(consumer,"consumer 1").start();
        new Thread(consumer,"consumer 2").start();

     Thread.sleep(3000);                                  // give them time to finish
        System.out.println("Done");
    }
}