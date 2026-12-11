public class Main {
    static class Box {
        private int number;
        private boolean hasNumber = false;

        synchronized void put(int value) throws InterruptedException {
            while (hasNumber) {
                wait();
            }
            number = value;
            hasNumber = true;
            System.out.println("Made: " + number);
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (!hasNumber) {
                wait();
            }
            hasNumber = false;
            System.out.println("Used: " + number);
            notifyAll();
            return number;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Box box = new Box();
        Thread producer = new Thread(() -> {
            for (int number = 1; number <= 3; number++) {
                try {
                    box.put(number);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                try {
                    box.take();
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
}
