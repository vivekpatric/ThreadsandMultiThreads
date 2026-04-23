import java.util.*;
public class LearningThreads  extends  Thread{
    String name;
    LearningThreads(String name){
       this.name = name;
    }
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            try {
                sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName());
        }
    }


}
