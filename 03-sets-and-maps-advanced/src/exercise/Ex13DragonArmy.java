/*
private static class Dragon {
    final private String name;
    final private String type;
    final private Integer damage;
    final private Integer health;
    final private Integer armor;

    private Dragon(
            String type,
            String name,
            Integer damage,
            Integer health,
            Integer armor
    ) {
        this.type = type;
        this.name = name;
        this.damage = damage == null ? 45 : damage;
        this.health = health == null ? 250 : health;
        this.armor = armor == null ? 10 : armor;
    }

    private String getName() {
        return this.name;
    }

    private String getType() {
        return this.type;
    }

    private Integer getDamage() {
        return damage;
    }

    private Integer getHealth() {
        return health;
    }

    private Integer getArmor() {
        return armor;
    }

    private String formatDragon() {
//        -{Name} -> damage: {damage}, health: {health}, armor: {armor}

        return String.format(
                "-%s -> damage: %d, health: %d, armor: %d",
                this.name, this.damage, this.health, this.armor
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.type);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Dragon)) return false;

        return this.name.equals(((Dragon) obj).name)
                && this.type.equals(((Dragon) obj).type);
    }
}
*/

private record Dragon(String type, String name, Integer damage, Integer health, Integer armor) {
    private Dragon(
            String type,
            String name,
            Integer damage,
            Integer health,
            Integer armor
    ) {
        this.type = type;
        this.name = name;
        this.damage = damage == null ? 45 : damage;
        this.health = health == null ? 250 : health;
        this.armor = armor == null ? 10 : armor;
    }

    private String formatDragon() {
//        -{Name} -> damage: {damage}, health: {health}, armor: {armor}

        return String.format(
                "-%s -> damage: %d, health: %d, armor: %d",
                this.name, this.damage, this.health, this.armor
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.type);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Dragon)) return false;

        return this.name.equals(((Dragon) obj).name)
                && this.type.equals(((Dragon) obj).type);
    }
}

void main() {
    Map<String, Set<Dragon>> typeDragons = readData();
    IO.println(getFmtOutput(typeDragons));
}

private String getFmtOutput(Map<String, Set<Dragon>> typeDragons) {
    StringBuilder sb = new StringBuilder();
    for (Map.Entry<String, Set<Dragon>> e : typeDragons.entrySet()) {
        sb.append(getAggregatedTypeOutput(e))
                .append(System.lineSeparator())
                .append(e.getValue().stream()
                        .map(Dragon::formatDragon)
                        .collect(Collectors.joining(System.lineSeparator())))
                .append(System.lineSeparator());
    }

    return sb.toString();
}

private String getAggregatedTypeOutput(Map.Entry<String, Set<Dragon>> e) {
//    {Type}::({damage}/{health}/{armor})
    final String FMT_TYPE = "%s::(%.2f/%.2f/%.2f)";
    double sumDamage = 0d;
    double sumHealth = 0d;
    double sumArmor = 0d;
    int count = e.getValue().size();

    for (Dragon d : e.getValue()) {
        sumDamage += d.damage();
        sumHealth += d.health();
        sumArmor += d.armor();
    }

    return FMT_TYPE.formatted(e.getKey(), sumDamage / count, sumHealth / count, sumArmor / count);
}

private Map<String, Set<Dragon>> readData() {
    Map<String, Set<Dragon>> typeDragons = new LinkedHashMap<>();
    int lines = Integer.parseInt(IO.readln());

    for (int l = 0; l < lines; l++) {
        Dragon dragon = parseDragon(IO.readln());
        typeDragons.putIfAbsent(dragon.type(), new TreeSet<>(Comparator.comparing(Dragon::name)));
        typeDragons.get(dragon.type()).add(dragon);
    }

    return typeDragons;
}

private Dragon parseDragon(String input) {
//    {type} {name} {damage} {health} {armor}

    String[] split = input.split("\\s");
    String type = split[0];
    String name = split[1];
    Integer damage = parseStatInput(split[2]);
    Integer health = parseStatInput(split[3]);
    Integer armor = parseStatInput(split[4]);

    return new Dragon(type, name, damage, health, armor);
}

private Integer parseStatInput(String s) {
    return "null".equals(s) ? null : Integer.parseInt(s);
}