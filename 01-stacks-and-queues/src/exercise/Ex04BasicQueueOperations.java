void main() {
    int[] params = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int enqueueCount = params[0];
    int pollCount = params[1];
    int elementToCheck = params[2];

    int[] elements = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();

    Queue<Integer> queue = new ArrayDeque<>();

    for (int i = 0; i < enqueueCount; i++) queue.offer(elements[i]);
    for (int i = 0; i < pollCount; i++) queue.poll();

    if (queue.contains(elementToCheck)) IO.println(true);
    else IO.println(queue.stream()
            .min(Integer::compare)
            .orElse(0));
}