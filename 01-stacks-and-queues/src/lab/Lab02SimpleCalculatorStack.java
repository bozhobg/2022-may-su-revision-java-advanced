void main() {
    String[] tokens = IO.readln().split(" ");
    ArrayDeque<String> stack = new ArrayDeque<>();
    Collections.addAll(stack, tokens);

    while (stack.size() > 1) {
        int first = Integer.parseInt(stack.pop());
        String op = stack.pop();
        int second = Integer.parseInt(stack.pop());

        switch (op) {
            case "+" -> stack.push(String.valueOf(first + second));
            case "-" -> stack.push(String.valueOf(first - second));
        }
    }

    IO.println(stack.pop());
}