void main() {
    Map<String, List<Double>> studentGrades = new TreeMap<>();
    readData(studentGrades);
    printAverage(studentGrades);

//    George
//    4.36 5.50 3.30 5.63 2.57 5.75 2.81 4.89
//    Expected: 4.351249999999999   -> manually calculate sum / size
//    Actual:   4.35125             -> with stream API average, or even DecimalFormat/BigDecimal
}

private void printAverage(Map<String, List<Double>> studentGrades) {
    IO.println(studentGrades.entrySet().stream()
            .map(e ->
                    String.format("%s is graduated with %s",
                            e.getKey(),
                            getAverageGradesFormatted(e.getValue())))
            .collect(Collectors.joining("\n"))
    );
}

private double getAverageGradesFormatted(List<Double> grades) {
//    double v = grades.stream()
//            .mapToDouble(Double::valueOf)
//            .average()
//            .orElse(0)

//    DecimalFormat df = new DecimalFormat("#.################");
//    return df.format(v);

//    return String.valueOf(v);

    double sum = 0;
    for (Double g : grades) sum += g;

    return sum / grades.size();
}

private void readData(Map<String, List<Double>> studentGrades) {
    int entries = Integer.parseInt(IO.readln());
    for (int e = 0; e < entries; e++) {
        String student = IO.readln();
        studentGrades.putIfAbsent(student, new ArrayList<>());
        studentGrades.get(student).addAll(
                Arrays.stream(IO.readln().split("\\s"))
                        .map(Double::valueOf)
                        .toList());
    }
}