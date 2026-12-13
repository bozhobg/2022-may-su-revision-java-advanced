void main() {
    IO.println(
            Arrays.stream(IO.readln().split("\\s+"))
//                    Comparator on wrapped object with #compareTo()
//                    .map(Integer::valueOf)
                    .map(Integer::parseInt) // mapping to Obj impl Comparable to use sorted(...), primitive doesn't impl
                    .sorted(Comparator.reverseOrder())
//                    .sorted((n2, n1) -> n1.compareTo(n2))
                    .limit(3)
                    .map(String::valueOf)
                    .collect(Collectors.joining(" "))
    );
}