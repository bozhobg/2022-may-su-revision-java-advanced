void main() {
    ArrayDeque<String> history = new ArrayDeque<>();
    String input = IO.readln();

    while (!"Home".equals(input)) {
        switch (input) {
            case "back":
                if (history.size() <= 1) {
                    IO.println("no previous URLs");
                } else {
                    history.pop();
                    IO.println("%s".formatted(history.peek()));
                }
                break;
            default:
                history.push(input);
                IO.println(input);
                break;
        }

        input = IO.readln();
    }
}