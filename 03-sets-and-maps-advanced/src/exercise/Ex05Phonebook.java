void main() {
    Map<String, String> nameNumber = new HashMap<>();
    String input = IO.readln();

    while (!"search".equals(input)) {
        String[] contact = input.split("-");
        nameNumber.put(contact[0], contact[1]);

        input = IO.readln();
    }

    input = IO.readln();
    while (!"stop".equals(input)) {
        String number = nameNumber.get(input);
        IO.println(number == null
                ? "Contact %s does not exist.".formatted(input)
                : "%s -> %s".formatted(input, number)
        );

        input = IO.readln();
    }
}