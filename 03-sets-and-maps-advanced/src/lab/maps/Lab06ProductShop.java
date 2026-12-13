void main() {
    Map<String, Map<String, Double>> shopProductPrices = new TreeMap<>();
    readData(shopProductPrices);
    printShops(shopProductPrices);
}

private void printShops(Map<String, Map<String, Double>> shopProductPrices) {
    IO.println(
            shopProductPrices.entrySet().stream()
                    .map(e -> String.format("%s->\n%s",
                            e.getKey(),
                            e.getValue().entrySet().stream()
                                    .map(p -> String.format("Product: %s, Price: %.1f",
                                            p.getKey(),
                                            p.getValue()))
                                    .collect(Collectors.joining("\n"))))
                    .collect(Collectors.joining("\n"))
    );
}

private void readData(Map<String, Map<String, Double>> shopProductPrices) {
    String input = IO.readln();

    while (!"Revision".equals(input)) {
        String[] data = input.split(",\\s+");
        String shop = data[0];
        String product = data[1];
        double price = Double.parseDouble(data[2]);

        shopProductPrices.putIfAbsent(shop, new LinkedHashMap<>());
        shopProductPrices.get(shop).put(product, price);

        input = IO.readln();
    }
}