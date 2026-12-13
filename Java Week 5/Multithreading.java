class NumberThread extends Thread {

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}

class MessageThread extends Thread {

    public void run() {
        System.out.println("Learning Java Multithreading");
    }
}

class Multithreading {

    public static void main(String[] args) {

        NumberThread t1 = new NumberThread();
        MessageThread t2 = new MessageThread();

        t1.start();
        t2.start();
    }
}
