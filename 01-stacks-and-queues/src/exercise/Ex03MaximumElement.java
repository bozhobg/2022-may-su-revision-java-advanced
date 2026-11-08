void main() {
    int count = Integer.parseInt(IO.readln());
    Deque<Integer> stack = new ArrayDeque<>();

    for (int l = 0; l < count; l++) {
        int[] input = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
        switch (input[0]) {
            case 1 -> stack.push(input[1]);
            case 2 -> stack.pop();
            case 3 -> IO.println(stack.stream()
                    .max(Integer::compare)
                    .orElse(null)
            );
        }
    }
}