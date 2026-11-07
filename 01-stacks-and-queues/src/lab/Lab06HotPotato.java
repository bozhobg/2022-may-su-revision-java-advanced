void main() {
    Deque<String> childrenQueue = new ArrayDeque<>();
    Arrays.stream(IO.readln().split("\\s+"))
            .forEach(c -> childrenQueue.offer(c));
    int count = Integer.parseInt(IO.readln());

    while (childrenQueue.size() > 1) {
        for (int i = 1; i < count; i++) childrenQueue.offer(childrenQueue.poll());
        IO.println("Removed %s".formatted(childrenQueue.poll()));
    }

    IO.println("Last is %s".formatted(childrenQueue.poll()));
}
