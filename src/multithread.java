class multi extends Thread {
    public void run() {
        System.out.println("Thread1");
    }
}
    class multi4 extends Thread {
        public void run() {
            System.out.println("Thread2");
        }
    }

    public class multithread {
        public static void main(String[] args) {
            Thread t1 = new multi();
            t1.start();
            Thread t2 = new multi4();
            t2.start();
        }
    }
