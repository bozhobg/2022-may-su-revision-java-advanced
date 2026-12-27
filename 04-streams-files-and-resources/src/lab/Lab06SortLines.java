import utils.PathFormatters;

void main() {
    final int POSTFIX = 1;
    Path inputPath = Path.of("src", "inputs", "input" + POSTFIX + ".txt");
    Path outputPath = Path.of(PathFormatters.generateOutputPathAsString(this.getClass(), POSTFIX));

    try {
        List<String> lines = Files.readAllLines(inputPath);
        lines = lines.stream()
                .filter(l -> !l.isEmpty())
                .collect(Collectors.toList());
        Collections.sort(lines);
        Files.write(outputPath, lines);
    } catch (IOException e) {
        e.printStackTrace();
    }
}