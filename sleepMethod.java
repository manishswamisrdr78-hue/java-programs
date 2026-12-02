class A extends Thread {
    public void run() {
        for (int i = 1; i<=5; i++) {
            System.out.println("From ThreadA.  i = " + i);
            
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
            
        }
    }
}


class sleepMethod {
    public static void main(String[] args) {
        A a = new A();
        a.start();
    }
    
}
