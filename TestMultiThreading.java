class MyRunnableTask implements Runnable {
    private String taskName;

    public MyRunnableTask(String name) {
        this.taskName = name;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread " + taskName + " is running. Count: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Thread " + taskName + " has finished.");
    }
}

public class TestMultiThreading{
    public static void main(String[] args) {
        System.out.println("Main thread started.");

        Thread thread1 = new Thread(new MyRunnableTask("One"));
        Thread thread2 = new Thread(new MyRunnableTask("Two"));

        thread1.start();
        thread2.start();

        System.out.println("Main thread finished.");
    }
}
