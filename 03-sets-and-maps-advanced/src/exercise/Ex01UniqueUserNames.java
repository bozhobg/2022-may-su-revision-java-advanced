void main() {
    Set<String> usernames = new LinkedHashSet<>();
    int lines = Integer.parseInt(IO.readln());

    for (int l = 0; l < lines; l++) usernames.add(IO.readln());

    usernames.forEach(IO::println);
}