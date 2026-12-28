public class VirtualThread {
    public static void main(String... args){
        Runnable runnbale = ()-> {
            for(int i =0;i<10;i++){
                System.out.println("i: "+i);
            }
        };

        Thread thread1 = Thread.ofVirtual().start(runnbale);

        Thread unstartedViT = Thread.ofVirtual().unstarted(runnbale);
    }
}
