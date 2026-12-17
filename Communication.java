class Shared {

    synchronized void display() {

        try {
            System.out.println("Thread is waiting");

            wait();

            System.out.println("Thread is resumed");
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Communication {

    public static void main(String[] args) {

        Shared obj = new Shared();

        Thread t1 = new Thread(() -> {
            obj.display();
        });

        Thread t2 = new Thread(() -> {

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

            synchronized(obj) {
                obj.notify();
            }
        });

        t1.start();
        t2.start();
    }
}