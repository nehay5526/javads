public class ExcecutorSerTest {
    static class Task implements Runnable{
        @Override 
        public void run(){
            System.out.println("Thread Name: "+Thread.currentThread().getName());
        }
    }
public static void main(String... args){
    for(int i =0;i<10;i++){
        Thread thread = new Thread(new Task());
        thread.start();
    }
    System.out.println("Thread Name: "+Thread.currentThread().getName());
}

}
 

