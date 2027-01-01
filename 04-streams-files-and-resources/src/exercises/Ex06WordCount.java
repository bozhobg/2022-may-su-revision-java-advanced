import utils.PathFormatters;

void main() {
    Map<String, Integer> mapWordCount = getWordCountMap(
            PathFormatters.EX_INPUT_PATH_FORMAT.formatted("words.txt"));
    String outLocation = PathFormatters.generateOutputPathAsString(this.getClass());

    try (BufferedReader inBR = new BufferedReader(
            new FileReader(PathFormatters.EX_INPUT_PATH_FORMAT.formatted("text.txt")));
         PrintWriter outPW = new PrintWriter(new FileWriter(outLocation))
    ) {
        String line;

        while ((line = inBR.readLine()) != null) {
            for (String w : line.split("\\s+")) {
                mapWordCount.computeIfPresent(w, (k, oldV) -> oldV + 1);
            }
        }

        mapWordCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(e -> outPW.printf("%s - %d\n".formatted(e.getKey(), e.getValue())));

    } catch (IOException ioe) {
        ioe.printStackTrace();
    }

}

private Map<String, Integer> getWordCountMap(String wordsLocation) {
    Map<String, Integer> mapWordCount = new HashMap<>();

    try (BufferedReader inBR = Files.newBufferedReader(Path.of(wordsLocation))) {
        String line;

        while ((line = inBR.readLine()) != null) {
            Arrays.stream(line.split("\\s+"))
                    .forEach(w -> mapWordCount.putIfAbsent(w, 0));
        }
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }

    return mapWordCount;
}