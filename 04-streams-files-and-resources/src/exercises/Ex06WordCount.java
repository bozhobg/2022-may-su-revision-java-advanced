import utils.PathFormatters;

void main() {
    Map<String, String> mapLowercaseOriginal = getLowercaseWordOriginalMap(
            PathFormatters.EX_INPUT_PATH_FORMAT.formatted("words.txt"));
    Map<String, Integer> mapWordCount = getWordCountMap(mapLowercaseOriginal);

    String outLocation = PathFormatters.generateOutputPathAsString(this.getClass());

    try (BufferedReader inBR = new BufferedReader(
            new FileReader(PathFormatters.EX_INPUT_PATH_FORMAT.formatted("text.txt")));
         PrintWriter outPW = new PrintWriter(new FileWriter(outLocation))
    ) {
        String line;

        while ((line = inBR.readLine()) != null) {
            for (String w : line.split("\\s+")) {
                mapWordCount.computeIfPresent(w.toLowerCase(), (k, oldV) -> oldV + 1);
            }
        }

        outPW.print(mapWordCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .map(e -> ("%s - %d"
                        .formatted(mapLowercaseOriginal.get(e.getKey()), e.getValue())))
                .collect(Collectors.joining(System.lineSeparator()))
        );

    } catch (IOException ioe) {
        ioe.printStackTrace();
    }

}

private Map<String, String> getLowercaseWordOriginalMap(String wordsLocation) {
    Map<String, String> mapLowercaseOriginal = new HashMap<>();

    try (BufferedReader inBR = Files.newBufferedReader(Path.of(wordsLocation))) {
        String line;

        while ((line = inBR.readLine()) != null) {
            Arrays.stream(line.split("\\s+"))
                    .forEach(w -> mapLowercaseOriginal.putIfAbsent(w.toLowerCase(), w));
        }
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }

    return mapLowercaseOriginal;
}

private Map<String, Integer> getWordCountMap(Map<String, String> mapLowercaseOriginal) {
    return mapLowercaseOriginal.keySet().stream()
            .collect(Collectors.toMap(k -> k, v -> 0));
}