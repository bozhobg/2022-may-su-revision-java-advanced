void main() {
    int size = Integer.parseInt(IO.readln());
    Deque<Integer> deque = new ArrayDeque<>();
    Arrays.stream(IO.readln().split("\\s+"))
            .map(Integer::valueOf)
            .forEach(deque::push);
    int days = 0;

    while (true) {
        days++;

        for (int p = size - 1; p > 0; p--) {
            Integer pop = deque.pop();
            Integer peek = deque.peek();

            if (pop <= peek) deque.addLast(pop);
        }

        deque.addLast(deque.pop());

        if (size != deque.size()) {
            size = deque.size();
        } else {
            IO.println(days - 1);
            break;
        }
//        IO.println(deque.toString());
    }

}