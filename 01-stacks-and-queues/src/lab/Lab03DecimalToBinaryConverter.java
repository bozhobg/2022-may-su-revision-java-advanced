void main() {
    int base = 2;
    int number = Integer.parseInt(IO.readln());
    Deque<Integer> baseStack = new ArrayDeque<>();

    while (number > 0) {
        baseStack.push(number % 2);
        number = number / 2;
    }

    while (!baseStack.isEmpty()) IO.print(baseStack.pop());
}