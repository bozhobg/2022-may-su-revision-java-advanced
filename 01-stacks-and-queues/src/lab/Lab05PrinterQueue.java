void main() {
    Deque<String> printerQueue = new ArrayDeque<>();
    String input = IO.readln();

    while (!"print".equals(input)) {
        switch (input) {
            case "cancel":
                if (printerQueue.isEmpty()) IO.println("Printer is on standby");
                else IO.println("Canceled %s".formatted(printerQueue.poll()));
                break;
            default:
                printerQueue.offer(input);
        }

        input = IO.readln();
    }

    while (!printerQueue.isEmpty()) IO.println(printerQueue.pollFirst());
}