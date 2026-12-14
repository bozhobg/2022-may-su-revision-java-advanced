private static class Country implements Comparable<Country> {

    private String name;
    private Map<String, Long> citiesWithPopulation;
    //      reduce complexity by storing and updating total population in-class => updating cities in-class
    private long totalPopulation;

    Country(String name) {
        this.name = name;
        citiesWithPopulation = new HashMap<>();
    }

    String getName() {
        return this.name;
    }

    long getTotalPopulation() {
        return this.totalPopulation;
    }

    void addCity(String city, long population) {
        this.citiesWithPopulation.putIfAbsent(city, population);
        this.totalPopulation += population;
    }

    private String parseCitiesToString(Map<String, Long> citiesWithPopulation) {

        return this.citiesWithPopulation.entrySet().stream()
                .sorted((c1, c2) ->
                        c1.getValue() > c2.getValue()
                                ? -1
                                : (c1.getValue().equals(c2.getValue()))
                                ? c1.getKey().compareTo(c2.getKey())
                                : 1)
                .map(e -> String.format("=>%s: %d", e.getKey(), e.getValue()))
                .collect(Collectors.joining("\n"));
    }

    @Override
    public int compareTo(Country o) {
        long tPop = this.getTotalPopulation();
        long oPop = o.getTotalPopulation();

        return tPop > oPop ? -1 : (tPop == oPop) ? this.getName().compareTo(o.getName()) : 1;
    }

    @Override
    public String toString() {
        return "%s (total population: %d)\n%s".formatted(
                this.name,
                this.totalPopulation,
                parseCitiesToString(this.citiesWithPopulation)
        );
    }
}

void main() {
    String input = IO.readln();
    Map<String, Country> countries = new TreeMap<>();

    while (!"report".equals(input)) {
        String[] split = input.split("\\|");
        String city = split[0];
        String countryName = split[1];
        long pop = Long.parseLong(split[2]);

        countries.putIfAbsent(countryName, new Country(countryName));
        Country country = countries.get(countryName);
        country.addCity(city, pop);

        input = IO.readln();
    }

    IO.println(countries.values().stream()
            .sorted(Country::compareTo)
            .map(Country::toString)
            .collect(Collectors.joining("\n"))
    );
}
