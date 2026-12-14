void main() {
    String input = IO.readln();
    Map<String, Map<String, Long>> countryWithCitiesPopulation = new HashMap<>();
    Map<String, Long> countryPopulation = new HashMap<>();

    while (!"report".equals(input)) {
        String[] data = input.split("\\|");
        String city = data[0];
        String country = data[1];
        long population = Long.parseLong(data[2]);

        countryPopulation.merge(country, population, Long::sum);

        countryWithCitiesPopulation.putIfAbsent(country, new HashMap<>());
        countryWithCitiesPopulation.get(country).put(city, population);

        input = IO.readln();
    }

//    printDataSingleStreamAndMap(countryWithCitiesPopulation);
    printDataAggregatedMap(countryPopulation, countryWithCitiesPopulation);
}

private void printDataAggregatedMap(
        Map<String, Long> countryPopulation,
        Map<String, Map<String, Long>> countryWithCitiesPopulation
) {
    final String countryFormat = "%s (total population: %d)\n%s";
    final String citiesFormat = "=>%s: %d";

    IO.println(
            countryPopulation.entrySet().stream()
                    .sorted((e1, e2) -> {
                        long pop1 = e1.getValue();
                        long pop2 = e2.getValue();
                        String city1 = e1.getKey();
                        String city2 = e2.getKey();

                        return pop1 < pop2 ? 1 : (pop1 == pop2) ? city1.compareTo(city2) : -1; // pop desc, then name asc
                    })
                    .map(e -> String.format(countryFormat,
                            e.getKey(),
                            e.getValue(),
                            countryWithCitiesPopulation.get(e.getKey()).entrySet().stream()
                                    .sorted(this::compareCityEntries)
                                    .map(c -> String.format(citiesFormat,
                                            c.getKey(),
                                            c.getValue())
                                    )
                                    .collect(Collectors.joining("\n"))
                    ))
                    .collect(Collectors.joining("\n"))
    );
}

private void printDataSingleStreamAndMap(Map<String, Map<String, Long>> countryWithCitiesPopulation) {
    final String countryFormat = "%s (total population: %d)\n%s";
    final String citiesFormat = "=>%s: %d";

    IO.println(
            countryWithCitiesPopulation.entrySet().stream()
                    .sorted(this::compareCountryEntries)
                    .map(e -> countryFormat.formatted(
                            e.getKey(),
                            calculateTotalPopulation(e.getValue()),
                            e.getValue().entrySet().stream()
                                    .sorted(this::compareCityEntries)
                                    .map(city -> citiesFormat.formatted(city.getKey(), city.getValue()))
                                    .collect(Collectors.joining("\n"))
                    ))
                    .collect(Collectors.joining("\n"))
    );
}

private int compareCityEntries(Map.Entry<String, Long> city1, Map.Entry<String, Long> city2) {
    // descending by pop, asc by nae
    int result = Long.compare(city2.getValue(), city1.getValue());
    if (result == 0) result = city1.getValue().compareTo(city2.getValue());
    return result;
}

private int compareCountryEntries(Map.Entry<String, Map<String, Long>> e1, Map.Entry<String, Map<String, Long>> e2) {
    // descending by pop, asc by nae
    int result = Long.compare(calculateTotalPopulation(e2.getValue()), calculateTotalPopulation(e1.getValue()));
    if (result == 0) result = e1.getKey().compareTo(e2.getKey());
    return result;
}

private long calculateTotalPopulation(Map<String, Long> cityPopulation) {
    return cityPopulation.values().stream()
            .mapToLong(Long::valueOf)
            .sum();
}