

public class PrintOddEven{
    private int number =1;
    private final int max = 10;

    public synchronized void printOdd(){
        while(number<max){
            if(number%2==1){
                System.out.println(number + " " + Thread.currentThread().getName());
                number++;
                notify();
            }else{
                try{
                    wait();
                }catch(InterruptedException e){
                 Thread.currentThread().interrupt(); 
                 return;
                }
            }
        }
    }

    public synchronized void printEven(){
        while(number<max){
            if(number%2==0){
                System.out.println(number+ " " + Thread.currentThread().getName());
                number++;
                notify();
            }else{
                try{
                    wait();
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt(); 
                    return;
                }
            }
        }
    }

    public static void main(String... args){
        PrintOddEven printOddEven = new PrintOddEven();
        Thread oddThread = new Thread(printOddEven::printOdd,"ODD THREAD");
        Thread evenThread = new Thread(printOddEven::printEven,"EVEN THREAD");

        oddThread.start();
        evenThread.start();

    }
}