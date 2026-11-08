void main() {
    Deque<Long> fibonacciQueue = new ArrayDeque<>();
    long number = Integer.parseInt(IO.readln());
    fibonacciQueue.offer(0L);
    fibonacciQueue.offer(1L);

    for (int f = 1; f <= number; f++) {
        fibonacciQueue.offer(fibonacciQueue.poll() + fibonacciQueue.peekLast());
    }

    IO.println(fibonacciQueue.peekLast());
}