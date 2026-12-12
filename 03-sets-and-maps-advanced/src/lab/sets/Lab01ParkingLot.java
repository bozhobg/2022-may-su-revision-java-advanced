void main() {
    String input = IO.readln();
    Set<String> numbers = new LinkedHashSet<>();

    while (!"END".equals(input)) {
        String[] command = input.split(",\\s+");
        String direction = command[0];
        String number = command[1];

        switch (direction) {
            case "IN":
                numbers.add(number);
                break;

            case "OUT":
                numbers.remove(number);
                break;
        }

        input = IO.readln();
    }

    printNumber(numbers);
}

private void printNumber(Set<String> numbers) {
    if (numbers.isEmpty()) IO.println("Parking Lot is Empty");
    else IO.println(String.join("\n", numbers));
}