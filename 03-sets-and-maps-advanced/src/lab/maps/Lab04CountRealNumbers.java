void main() {
    double[] doubles = Arrays.stream(IO.readln().split("\\s+"))
            .mapToDouble(Double::parseDouble)
            .toArray();

    Map<Double, Integer> realNumbersCount = new LinkedHashMap<>();
//    IO.println("--- merge(key, value, (oldValue, value) -> newValue) ---");
    for (double d : doubles) {
        realNumbersCount.merge(d, 1, Integer::sum);
    }
    printCount(realNumbersCount);

//    realNumbersCount = new LinkedHashMap<>();
//    IO.println("--- put ---");
//    for (double d : doubles) {
//        realNumbersCount.put(d, realNumbersCount.get(d) == null ? 1 : realNumbersCount.get(d) + 1);
//    }
//    printCount(realNumbersCount);
//
//    realNumbersCount = new LinkedHashMap<>();
//    IO.println("--- putIfAbsent ---");
//    for (double d : doubles) {
//        realNumbersCount.putIfAbsent(d, 0);
//        realNumbersCount.put(d, realNumbersCount.get(d) + 1);
//    }
//    printCount(realNumbersCount);
//
//    realNumbersCount = new LinkedHashMap<>();
//    IO.println("--- compute(key, (key, oldValue) -> newValue) ---");
//    for (double d : doubles) realNumbersCount.compute(d, (k, v) -> v == null ? 1 : v + 1);
//    printCount(realNumbersCount);
}

private void printCount(Map<Double, Integer> realNumbersCount) {
    realNumbersCount.entrySet().stream()
            .map(e -> "%.1f -> %d".formatted(e.getKey(), e.getValue()))
            .forEach(IO::println);
}