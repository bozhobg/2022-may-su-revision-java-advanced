void main() {
    Map<String, Map<String, Integer>> venueWithArtistsSum = readData();
    IO.println(getFormattedOutput(venueWithArtistsSum));
}

private String getFormattedOutput(Map<String,Map<String, Integer>> venueWithArtistsSum) {
    final String FMT_ARTIST = "#  %s -> %d";
    StringBuilder sb = new StringBuilder();

    for (Map.Entry<String, Map<String, Integer>> venue : venueWithArtistsSum.entrySet()) {
        sb.append(venue.getKey()).append(System.lineSeparator());
        venue.getValue().entrySet().stream()
                .sorted(this::artistComparator)
                .map(e -> FMT_ARTIST.formatted(e.getKey(), e.getValue()))
                .forEach(s -> sb.append(s).append(System.lineSeparator()));
    }

    return sb.toString();
}

private int artistComparator(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
    int res = e2.getValue().compareTo(e1.getValue());
    return res != 0 ? res : e1.getKey().compareTo(e2.getKey());
}

private Map<String, Map<String, Integer>> readData() {
//    {singer} @{venue} {ticketsPrice} {ticketsCount}
    Map<String, Map<String, Integer>> venueWithArtistsSum = new LinkedHashMap<>();
    String regex = "^([\\w ]+)\\s@([\\w ]+)\\s(\\d{1,3})\\s(\\d{1,6})$";
    Pattern pattern = Pattern.compile(regex);
    String input = IO.readln();

    while (!"End".equals(input)) {
        Matcher matcher = pattern.matcher(input);

        if (!matcher.find()) {
            input = IO.readln();
            continue;
        }

        String artist = matcher.group(1);
        String venue = matcher.group(2);
        int price = Integer.parseInt(matcher.group(3));
        int count = Integer.parseInt(matcher.group(4));

        venueWithArtistsSum.putIfAbsent(venue, new HashMap<>());
        Map<String, Integer> artistSum = venueWithArtistsSum.get(venue);
        int revenue = price * count;
        artistSum.merge(artist, revenue, Integer::sum);

        input = IO.readln();
    }

    return venueWithArtistsSum;
}