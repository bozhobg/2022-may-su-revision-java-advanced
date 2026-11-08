void main() {
    Deque<Character> parenthesesStack = new ArrayDeque<>();
    Character[] chars = IO.readln().chars()
            .mapToObj(i -> (char) i)
            .toArray(Character[]::new);

    if (chars.length == 0 || chars.length % 2 != 0) {
        IO.println("NO");
        return;
    }

    boolean isBalanced = true;

    for (char c : chars) {
        switch (c) {
            case '(', '[', '{':
                parenthesesStack.push(c);
                break;
            case ')', ']', '}':
                if (parenthesesStack.isEmpty()) isBalanced = false;
                else if (c == ')' && parenthesesStack.pop() != '(') isBalanced = false;
                else if (c == ']' && parenthesesStack.pop() != '[') isBalanced = false;
                else if (c == '}' && parenthesesStack.pop() != '{') isBalanced = false;
                break;
/*
            case ')':
                if (parenthesesStack.isEmpty() || parenthesesStack.pop() != '(') isBalanced = false;
                break;
            case ']':
                if (parenthesesStack.isEmpty() || parenthesesStack.pop() != '[') isBalanced = false;
                break;
            case '}':
                if (parenthesesStack.isEmpty() || parenthesesStack.pop() != '{') isBalanced = false;
                break;
*/
            default:
                isBalanced = false;
        }

        if (!isBalanced) break;
    }

    IO.println(isBalanced ? "YES" : "NO");
}