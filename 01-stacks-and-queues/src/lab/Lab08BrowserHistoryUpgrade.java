void main() {
    Deque<String> backStack = new ArrayDeque<>();
    Deque<String> forwardQueue = new ArrayDeque<>();
    String input = IO.readln();
    String currentURL = null;

    while (!"Home".equals(input)) {

        /*
        switch doesn't consider currentURL will be not null?
        */
        switch (input) {
            case "back":
                if (backStack.isEmpty()) {
                    IO.println("no previous URLs");
                    break;
                }

                forwardQueue.addFirst(currentURL);
                currentURL = backStack.pop();
                IO.println(currentURL);
                break;

            case "forward":
                if (forwardQueue.isEmpty()) {
                    IO.println("no next URLs");
                    break;
                }

                backStack.push(currentURL);
                currentURL = forwardQueue.poll();
                IO.println(currentURL);
                break;

            default:
                if (currentURL != null) backStack.push(currentURL);
                currentURL = input;
                IO.println(currentURL);
                forwardQueue.clear();
                break;
        }

        /*
        if ("back".equals(input)) {
            if (backStack.isEmpty()) {
                IO.println("no previous URLs");
                input = IO.readln();
                continue;
            } else {
                forwardQueue.addFirst(currentURL);
                currentURL = backStack.pop();
            }
        } else if ("forward".equals(input)) {
            if (forwardQueue.isEmpty()) {
                IO.println("no next URLs");
                input = IO.readln();
                continue;
            } else {
                backStack.push(currentURL);
                currentURL = forwardQueue.poll();
            }
        } else {
            backStack.push(currentURL);
            forwardQueue.clear();
            currentURL = input;
            input = IO.readln();
        }

         */

        input = IO.readln();
    }
}