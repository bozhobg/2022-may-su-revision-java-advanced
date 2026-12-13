void main() {
    String input = IO.readln();
    Map<String, Map<String, Integer>> userWithIPsCount = new TreeMap<>();
    String regex = "^IP=(?<ip>.{7,39})\\smessage=.*\\suser=(?<user>.{3,50})$";
    Pattern pattern = Pattern.compile(regex);

    while (!"end".equals(input)) {
        Matcher matcher = pattern.matcher(input);
        matcher.find();
        String ip = matcher.group("ip");
        String user = matcher.group("user");

        userWithIPsCount.putIfAbsent(user, new LinkedHashMap<>());
        Map<String, Integer> ipsCount = userWithIPsCount.get(user);
        ipsCount.merge(ip, 1, Integer::sum);

        input = IO.readln();
    }

    IO.println(
            userWithIPsCount.entrySet().stream()
                    .map(e -> String.format("%s:\n%s",
                            e.getKey(),
                            e.getValue().entrySet().stream()
                                    .map(i -> String.format("%s => %d.",
                                            i.getKey(),
                                            i.getValue()))
                                    .collect(Collectors.joining(", "))))
                    .collect(Collectors.joining("\n"))
    );
}