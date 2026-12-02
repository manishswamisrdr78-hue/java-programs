class Multi1 extends Thread {
    public void start() {
        for (int i = 1; i<=5; i++){
            System.out.println("From Thread 1 i = " + i);
        }
    }
}


class Multi2  {
    public void start() {
        for (int i = 1; i<=5; i++){
            System.out.println("From Thread 1 i = " + i);
        }
    }
}




class RunThread {
    public static void main(String[] args) {
        
    }
}
