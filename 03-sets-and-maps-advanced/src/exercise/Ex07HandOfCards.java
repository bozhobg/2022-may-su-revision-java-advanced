void main() {
    Map<String, Set<String>> playerCards = new LinkedHashMap<>();

    String regex = "^(?<player>.*):\\s(?<cards>.*)$";
    Pattern pattern = Pattern.compile(regex);

    String input = IO.readln();

    while (!"JOKER".equals(input)) {
        Matcher matcher = pattern.matcher(input);
        matcher.find();

        String player = matcher.group("player");
        playerCards.putIfAbsent(player, new HashSet<>());

        String[] cards = matcher.group("cards").split(",\\s");
        playerCards.get(player).addAll(List.of(cards));

        input = IO.readln();
    }

    IO.println(
            playerCards.entrySet().stream()
                    .map(e -> String.format("%s: %d",
                            e.getKey(),
                            e.getValue().stream()
                                    .mapToInt(this::parseCard)
                                    .sum()))
                    .collect(Collectors.joining("\n"))
    );
}

private int parseCard(String card) {
    char endChar = card.charAt(card.length() - 1);
    int multiplier = switch (endChar) {
        case 'S' -> 4;
        case 'H' -> 3;
        case 'D' -> 2;
        default -> 1;
    };

    char beforeLastChar = card.charAt(card.length() - 2);
    int faceValue = switch (beforeLastChar) {
        case 'J' -> 11;
        case 'Q' -> 12;
        case 'K' -> 13;
        case 'A' -> 14;
        default -> Integer.parseInt(card.substring(0, card.length() - 1));
    };

    return faceValue * multiplier;
}