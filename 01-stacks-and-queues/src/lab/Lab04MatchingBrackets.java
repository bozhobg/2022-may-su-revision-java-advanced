void main() {
    String expression = IO.readln();
    Deque<Integer> openIndex = new ArrayDeque<>();

    for (int i = 0; i < expression.length(); i++) {
        char charAtIndex = expression.charAt(i);

        switch (charAtIndex) {
            case '(' -> openIndex.push(i);
            case ')' -> IO.println(expression.substring(openIndex.pop(), i + 1));
        }
    }
}