public class Main {
    static class Message {
        private boolean ready = false;

        synchronized void read() throws InterruptedException {
            while (!ready) {
                wait();
            }
            System.out.println("Message received!");
        }

        synchronized void send() {
            ready = true;
            notify();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Message message = new Message();
        Thread reader = new Thread(() -> {
            try {
                message.read();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });
        reader.start();
        message.send();
        reader.join();
    }
}
