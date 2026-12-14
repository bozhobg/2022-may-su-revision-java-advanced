void main() {
    Map<String, Map<String, Integer>> userWithIpsDuration = readData();
    printOutput(userWithIpsDuration);
}

private void printOutput(Map<String, Map<String, Integer>> userWithIpsDuration) {
    IO.println(userWithIpsDuration.entrySet().stream()
            .map(this::formatUserData)
            .collect(Collectors.joining("\n")));
}

private String formatUserData(Map.Entry<String, Map<String, Integer>> userEntry) {
    return "%s: %d [%s]".formatted(
            userEntry.getKey(),
            userEntry.getValue().values().stream()
                    .mapToInt(Integer::intValue)
                    .sum(),
            String.join(", ", userEntry.getValue().keySet())
    );
}

private Map<String, Map<String, Integer>> readData() {
    int lines = Integer.parseInt(IO.readln());
    String regex = "^(?<ip>\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3})\\s(?<user>\\w{1,20})\\s(?<duration>\\d{1,4})";
    Pattern pattern = Pattern.compile(regex);

    Map<String, Map<String, Integer>> userWithIpDuration = new TreeMap<>();

    for (int l = 0; l < lines; l++) {
        Matcher matcher = pattern.matcher(IO.readln());
        matcher.find();
        String ip = matcher.group("ip");
        String user = matcher.group("user");
        int duration = Integer.parseInt(matcher.group("duration"));

        userWithIpDuration.putIfAbsent(user, new TreeMap<>());

        userWithIpDuration.get(user).merge(ip, duration, Integer::sum);
    }

    return userWithIpDuration;
}