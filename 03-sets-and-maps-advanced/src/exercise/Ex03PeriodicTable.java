void main() {
    int lines = Integer.parseInt(IO.readln());
    Set<String> uniqueElements = new TreeSet<>();

    for (int l = 0; l < lines; l++) {
        uniqueElements.addAll(List.of(IO.readln().split("\\s+")));
    }

    IO.println(uniqueElements.stream().collect(Collectors.joining(" ")));
}