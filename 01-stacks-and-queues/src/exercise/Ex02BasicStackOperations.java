void main() {
    Deque<Integer> stack = new ArrayDeque<>();
    int[] params = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int elementsCount = params[0];
    int popCount = params[1];
    int elementToCheck = params[2];

    int[] elements = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();

    for (int i = 0; i < elementsCount; i++) stack.push(elements[i]);
    for (int i = 0; i < popCount; i++) stack.pop();

    if (stack.contains(elementToCheck)) IO.println(true);
    else IO.println(stack.stream().min(Integer::compare).orElse(0));
}