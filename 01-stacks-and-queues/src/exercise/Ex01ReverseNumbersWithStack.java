void main() {
    Deque<Integer> numbersStack = new ArrayDeque<>();
    Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .forEach(numbersStack::push);
//    while (!numbersStack.isEmpty()) IO.print(numbersStack.pop() + " ");
    IO.println(numbersStack.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(" "))
    );
}