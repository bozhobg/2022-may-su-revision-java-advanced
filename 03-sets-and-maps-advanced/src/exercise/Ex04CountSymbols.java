void main() {
    Map<Character, Integer> charCount = new TreeMap<>();
    String input = IO.readln();

    for (char c : input.toCharArray()) {
//        charCount.putIfAbsent(c, 0);
//        charCount.put(c, charCount.get(c) + 1);
        charCount.merge(c, 1, Integer::sum);
    }

    IO.println(charCount.entrySet().stream()
            .map(e -> String.format("%c: %d time/s",
                    e.getKey(),
                    e.getValue()))
            .collect(Collectors.joining("\n")));
}