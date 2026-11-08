void main() {
    Deque<String> infixQueue = new ArrayDeque<>();
    Deque<String> postfixQueue = new ArrayDeque<>();
    Arrays.stream(IO.readln().split("\\s+"))
            .forEach(infixQueue::offer);
    Deque<String> operatorStack = new ArrayDeque<>();

    while (!infixQueue.isEmpty()) {
        String current = infixQueue.poll();

        switch (current) {
            case "(", "*", "/":
                operatorStack.push(current);
                break;
            case ")":
                popOperatorsUntilNextOpenBracketOrNoMore(postfixQueue, operatorStack, false);
                break;
            case "+", "-":
                popOperatorsUntilNextOpenBracketOrNoMore(postfixQueue, operatorStack, true);
                operatorStack.push(current);
                break;
            default:
                postfixQueue.offer(current);
        }
    }

    if (!operatorStack.isEmpty()) popOperatorsUntilNextOpenBracketOrNoMore(postfixQueue, operatorStack, false);

    IO.println(String.join(" ", postfixQueue));
}

private void popOperatorsUntilNextOpenBracketOrNoMore(Deque<String> postfixQueue, Deque<String> operatorStack, boolean isBracketClosed) {
    String poppedOperator;

    while (!operatorStack.isEmpty()) {
        poppedOperator = operatorStack.pop();

        if ("(".equals(poppedOperator)) {
            if (!isBracketClosed) {
                isBracketClosed = true;
                continue;
            }

            operatorStack.push(poppedOperator);
            break;
        }

        postfixQueue.offer(poppedOperator);
    }
}

/*
    Test cases:

    5 / ( 3 + 2 )
    5 3 2 + /

    5 / 3 + 2
    5 3 / 2 +

    5 + 3 / 2
    5 3 2 / +

    5 / ( ( 1 + 2 ) / 3 )
    5 1 2 + 3 / /

    5 / ( 3 / ( 1 + 2 ) )
    5 3 1 2 + / /

    5 / ( 3 + 1 / ( 1 + 2 ) )
    5 3 1 1 2 + / + /

    5 / ( 3 + 1 / ( 1 + 2 ) + 6)
    5 3 1 1 2 + / + 6 + /

    1 + 2 + 3
    1 2 + 3 +

    7 + 13 / ( 12 - 4 )
    7 13 12 4 - / +

    7 13 12 4 - / +

    ( 3 + x ) - y
    3 x + y -

    ( 3 + x ) * z - y
    3 x + z * y -
 */