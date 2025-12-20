public class Runner {
    public static void main(String[] args) {
        Queue q = new Queue();

        q.enQueue(5);
        q.enQueue(6);
        q.enQueue(7);
        q.enQueue(8);

        q.deQueue();
        q.deQueue();

        q.enQueue(70);
        q.enQueue(80);

        q.show();
    }
}
