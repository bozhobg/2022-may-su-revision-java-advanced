
void main() {
/*
    Map<String, String> materialLegendary = Map.of(
            "shards", "Shadowmourne",
            "fragments", "Valanyr",
            "motes", "Dragonwrath"
    );
*/
/*
    Map<String, String> materialLegendary = new HashMap<>() {{
        put("shards", "Shadowmourne");
        put("fragments", "Valanyr");
        put("motes", "Dragonwrath");
    }};
*/

    Map<String, String> materialLegendary = Map.ofEntries(
            Map.entry("shards", "Shadowmourne"),
            Map.entry("fragments", "Valanyr"),
            Map.entry("motes", "Dragonwrath")
    );

    Map<String, Integer> materialCount = new TreeMap<>();
    boolean isLegendaryFound = false;

    String regex = "(?<quantity>\\d+) (?<material>\\w+)";
    Pattern pattern = Pattern.compile(regex);

    while (!isLegendaryFound) {
        Matcher matcher = pattern.matcher(IO.readln());

        while (matcher.find()) {
            int quantity = Integer.parseInt(matcher.group("quantity"));
            String material = matcher.group("material").toLowerCase();

            int newQuantity = materialCount.merge(material, quantity, Integer::sum);

            if (materialLegendary.containsKey(material) && newQuantity >= 250) {
                IO.println(materialLegendary.get(material) + " obtained!");
                materialCount.put(material, materialCount.get(material) - 250);
                isLegendaryFound = true;
                break;
            }
        }
    }

    IO.println(materialLegendary.keySet().stream()
            .sorted((k1, k2) -> {
                Integer q1 = Objects.requireNonNullElse(materialCount.get(k1), 0);
//                q1 = q1 == null ? 0 : q1;
                Integer q2 = materialCount.get(k2);
                q2 = q2 == null ? 0 : q2;

                int res = q2.compareTo(q1);
                if (res == 0) return k1.compareTo(k2);

                return res;
            })
            .map(k -> "%s: %d".formatted(
                    k,
                    materialCount.get(k) == null ? 0 : materialCount.get(k))
            )
            .collect(Collectors.joining("\n"))
    );

    IO.println(materialCount.entrySet().stream()
            .filter(e -> !materialLegendary.containsKey(e.getKey()))
            .map(e -> "%s: %d".formatted(e.getKey(), e.getValue()))
            .collect(Collectors.joining("\n"))

    );
}