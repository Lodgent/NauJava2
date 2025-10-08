package org.example;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
public interface Task {
    void start();
    void stop();
}


class QueueProcessor implements Task {
    public static void main(String[] args) throws InterruptedException {
        QueueProcessor processor = new QueueProcessor();

        processor.start();

        processor.addData("Сообщение 1");
        processor.addData("Сообщение 2");
        processor.addData("Сообщение 3");

        Thread.sleep(2000);

        processor.stop();
    }



        private final Queue<String> queue = new LinkedList<>();
        private final AtomicBoolean running = new AtomicBoolean(false);
        private Thread worker;

        @Override
        public void start() {
            running.set(true);
            worker = new Thread(() -> {
                while (running.get()) {
                    synchronized (queue) {
                        if (!queue.isEmpty()) {
                            String data = queue.poll();
                            process(data);
                        }
                    }
                }
            });
            worker.start();
        }

        @Override
        public void stop() {
            running.set(false);
            synchronized (queue) {
                queue.notifyAll();
            }
        }


        public synchronized void addData(String data) {
            queue.add(data);
            synchronized (queue) {
                queue.notifyAll();
            }
        }


        private void process(String data) {
            System.out.println("Обрабатываем: " + data);
        }
    }

