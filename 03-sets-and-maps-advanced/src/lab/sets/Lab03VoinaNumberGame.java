void main() {
    LinkedHashSet<Integer> playerANumbersSet = readNumbers();
    LinkedHashSet<Integer> playerBNumbersSet = readNumbers();

    for (int t = 0; t < 50; t++) {
//        Intentionally done following example
//        Simultaneously removing with iterator and adding to Set throws ConcurrencyModificationException
        int a = playerANumbersSet.iterator().next();
        playerANumbersSet.remove(a);

        int b = playerBNumbersSet.iterator().next();
        playerBNumbersSet.remove(b);

//        IO.print(a + " " + b + "; ");

        if (a > b) {
            playerANumbersSet.add(a);
            playerANumbersSet.add(b);
        } else if (b > a) {
            playerBNumbersSet.add(a);
            playerBNumbersSet.add(b);
        }

        if (playerANumbersSet.isEmpty() || playerBNumbersSet.isEmpty()) break;
    }

    IO.println("%s player win!".formatted(getWinner(playerANumbersSet, playerBNumbersSet)));
}

private String getWinner(LinkedHashSet<Integer> playerANumbersSet, LinkedHashSet<Integer> playerBNumbersSet) {
    if (playerANumbersSet.isEmpty()) return "Second";
    else if (playerBNumbersSet.isEmpty()) return "First";

    int aSum = playerANumbersSet.stream()
            .mapToInt(Integer::intValue)
            .sum();
    int bSum = playerBNumbersSet.stream()
            .mapToInt(Integer::intValue)
            .sum();

    int compare = Integer.compare(aSum, bSum);

    if (compare < 0) return "Second";
    else if (compare == 0) return "Draw";
    else return "First";
}

private LinkedHashSet<Integer> readNumbers() {
    return Arrays.stream(IO.readln().split("\\s"))
            .map(Integer::valueOf)
            .collect(Collectors.toCollection(LinkedHashSet::new));
}