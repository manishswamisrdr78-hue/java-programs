class Multi1 extends Thread {
    public void run() {
        for (int i = 1; i<=5; i++) {
            System.out.println("From ThreadA  . i = " + i);

        }
    }
}


class Multi2 implements Runnable {
    public void run() {
        for (int j = 1; j<=5; j++) {
            System.out.println("From ThreadA  . j = " + j);
            
        }
    }
}



class ThreadCheck {
    public static void main(String[] args) {

        Multi1 m1 = new Multi1();
        m1.start();

        Multi2 m2 = new Multi2();
        
        new Thread(m2).start();
        
    }
}
