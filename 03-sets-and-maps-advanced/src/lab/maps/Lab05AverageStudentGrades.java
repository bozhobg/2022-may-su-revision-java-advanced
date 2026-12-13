void main() {
    TreeMap<String, List<Double>> studentGrades = new TreeMap<>();
    readGrades(studentGrades);

//    x2 complexity - 2 separate Stream API loops
//    studentGrades.forEach((k, v) -> {
//        IO.println("%s -> %s (avg: %.2f)".formatted(
//                k,
//                v.stream()
//                        .map("%.2f"::formatted)
//                        .collect(Collectors.joining(" ")),
//                v.stream()
//                        .mapToDouble(Double::doubleValue)
//                        .average()
//                        .orElse(0)
//        ));
//    });

    for (Map.Entry<String, List<Double>> e : studentGrades.entrySet()) {
        List<Double> grades = e.getValue();

        double sum = 0;
        StringBuilder sb = new StringBuilder();

        for (double d : grades) {
            sum += d;
            sb.append("%.2f ".formatted(d));
        }

        IO.println(String.format(
                "%s -> %s (avg: %.2f)",
                e.getKey(),
                sb.toString().trim(),
                sum / grades.size())
        );
    }
}

private void readGrades(TreeMap<String, List<Double>> studentGrades) {
    int count = Integer.parseInt(IO.readln());

    for (int i = 0; i < count; i++) {
        String[] data = IO.readln().split("\\s+");
        String name = data[0];
        double grade = Double.parseDouble(data[1]);

        studentGrades.putIfAbsent(name, new ArrayList<>());
        studentGrades.get(name).add(grade);
    }
}