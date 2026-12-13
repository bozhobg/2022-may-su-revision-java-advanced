void main() {
    LinkedHashMap<String, LinkedHashMap<String, Set<String>>> continentCountriesCities = new LinkedHashMap<>();
    readData(continentCountriesCities);
    printOutput(continentCountriesCities);
}

private void printOutput(LinkedHashMap<String, LinkedHashMap<String, Set<String>>> continentCountriesCities) {
    continentCountriesCities.forEach((k, v) -> {
        IO.println(String.format("%s:\n%s", k, formatCountriesWithCities(v)));
    });
}

private String formatCountriesWithCities(LinkedHashMap<String, Set<String>> countryCities) {

    return countryCities.entrySet().stream()
            .map(e -> String.format("  %s -> %s",
                    e.getKey(),
                    String.join(", ", e.getValue())))
            .collect(Collectors.joining("\n"));
}

private void readData(LinkedHashMap<String, LinkedHashMap<String, Set<String>>> continentCountryCapital) {
    int lines = Integer.parseInt(IO.readln());

    for (int i = 0; i < lines; i++) {
        String[] data = IO.readln().split("\\s+");
        String continent = data[0];
        String country = data[1];
        String city = data[2];

        continentCountryCapital.putIfAbsent(continent, new LinkedHashMap<>());
        continentCountryCapital.get(continent).putIfAbsent(country, new LinkedHashSet<>());
        continentCountryCapital.get(continent).get(country).add(city);
    }
}