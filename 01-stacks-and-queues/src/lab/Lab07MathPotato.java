void main() {
    Deque<String> childrenQueue = new ArrayDeque<>();
    Arrays.stream(IO.readln().split("\\s+"))
            .forEach(childrenQueue::offer);
    int count = Integer.parseInt(IO.readln());
    int cycle = 1;
    while (childrenQueue.size() > 1) {
        for (int i = 1; i < count; i++) childrenQueue.offer(childrenQueue.poll());

        if (isPrime(cycle)) IO.println("Prime " + childrenQueue.peek());
        else IO.println("Removed " + childrenQueue.poll());

        cycle++;
    }

    IO.println("Last is " + childrenQueue.poll());
}

private boolean isPrime(int number) {
//    for (int divider = 2; divider < number; divider++) if (number % divider == 0) return false;
    if (number == 1) return false;
    return IntStream.range(2, number).noneMatch(e -> number % e == 0);
}