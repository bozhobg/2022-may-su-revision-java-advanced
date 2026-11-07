void main() {
    int number = Integer.parseInt(IO.readln("Insert upper bound sum up number: "));
    IO.println("Big O complexities:");
    IO.println("Linear O(n): %d".formatted(addUpLinear(number)));
    IO.println("Constant O(1): %d".formatted(addUpConstant(number)));
}

int addUpLinear(int n) {
    int sum = 0;
    for (int i = 0; i <= n; i++) sum += i;
    return sum;
}

int addUpConstant(int n) {
    // largest boundary pair sum halved -> (0 + n) / 2, multiplied by total number count (including 0) -> n + 1
    return n / 2 * (n + 1);
}
