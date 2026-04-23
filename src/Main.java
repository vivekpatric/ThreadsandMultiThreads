//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
           LearningThreads t1 = new LearningThreads("FirstThread");
           LearningThreads t2 = new LearningThreads("SecondThread");
           t1.start();
           t2.setPriority(Thread.MAX_PRIORITY);
           t2.start();
           LearingThreadsUsingInterface t3 = new LearingThreadsUsingInterface();
           t3.run();
        System.out.println( Thread.currentThread().getName());
        System.out.println("Main thread");
    }
}