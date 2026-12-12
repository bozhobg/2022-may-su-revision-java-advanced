void main() {
    Map<String, TreeSet<String>> mapTypeGuests = readGuests();
    removeGuestsWhoCame(mapTypeGuests);
    printOutput(mapTypeGuests);
}

private void printOutput(Map<String, TreeSet<String>> mapTypeGuests) {
    TreeSet<String> vipSet = mapTypeGuests.get("VIP");
    TreeSet<String> regularSet = mapTypeGuests.get("regular");

    IO.println(vipSet.size() + regularSet.size());

    for (String vip : vipSet) IO.println(vip);
    for (String regular : regularSet) IO.println(regular);
}

private void removeGuestsWhoCame(Map<String, TreeSet<String>> mapTypeGuests) {
    String input = IO.readln();
    TreeSet<String> vipSet = mapTypeGuests.get("VIP");
    TreeSet<String> regularSet = mapTypeGuests.get("regular");

    while (!"END".equals(input)) {
        vipSet.remove(input);
        regularSet.remove(input);

        input = IO.readln();
    }
}

private Map<String, TreeSet<String>> readGuests() {
    Map<String, TreeSet<String>> mapTypeGuests = new HashMap<>();
    mapTypeGuests.put("VIP", new TreeSet<>());
    mapTypeGuests.put("regular", new TreeSet<>());

    String input = IO.readln();

    while (!"PARTY".equals(input)) {
        if (input.length() == 8) {
            if (Character.isDigit(input.charAt(0))) mapTypeGuests.get("VIP").add(input);
            else mapTypeGuests.get("regular").add(input);
        }

        input = IO.readln();
    }

    return mapTypeGuests;
}