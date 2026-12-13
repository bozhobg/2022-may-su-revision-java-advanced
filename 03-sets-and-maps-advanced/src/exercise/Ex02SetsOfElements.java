void main() {
    int[] lengths = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    Set<Integer> setA = new LinkedHashSet<>();
    Set<Integer> setB = new LinkedHashSet<>();
    Set<Integer> setIntersection = new LinkedHashSet<>();

    for (int a = 0; a < lengths[0]; a++) setA.add(Integer.parseInt(IO.readln()));
    for (int b = 0; b < lengths[1]; b++) setB.add(Integer.parseInt(IO.readln()));

    for (Integer e : setA) if (setB.contains(e)) setIntersection.add(e);

    IO.println(setIntersection.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" "))
    );
}