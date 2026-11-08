void main () {
    int n = Integer.parseInt(IO.readln());
    long[] mem = new long[n + 1];
    IO.println(fib(n, mem));
}

long fib(int n, long[] mem) {
    if (n <= 1) {
        if (n == 1) return mem[1] = 1;
        else if (n == 0) return mem[0];
    }

    if (mem[n] == 0) return mem[n] = fib(n - 1, mem) + fib(n -2, mem);

    return mem[n];
}