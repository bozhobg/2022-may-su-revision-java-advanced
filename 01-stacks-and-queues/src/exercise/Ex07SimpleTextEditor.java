void main() {
    int lines = Integer.parseInt(IO.readln());
    StringBuilder sb = new StringBuilder();
    Deque<String[]> commandStack = new ArrayDeque<>();

    for (int l = 0; l < lines; l++) {
        doCommand(IO.readln().split("\\s+"), sb, commandStack, true);
    }
}


private void doCommand(String[] command, StringBuilder sb, Deque<String[]> commandStack, boolean isNotUndo) {
    switch (command[0]) {
        case "1":
//                1 {string} -> appends
            sb.append(command[1]);
            if (isNotUndo) commandStack.push(new String[]{"2", String.valueOf(command[1].length())});
            break;

        case "2":
//                2 {count} -> erase the last count of elements from the text
            int[] startEndIndex = getStartEndIndex(sb, Integer.parseInt(command[1]));
            if (isNotUndo) commandStack.push(new String[]{"1", sb.substring(startEndIndex[0], startEndIndex[1])});
            sb.delete(startEndIndex[0], startEndIndex[1]);
            break;

        case "3":
//                3 {index} -> returns the element at position [index] from the text
            IO.println(sb.charAt(Integer.parseInt(command[1]) - 1));
            break;

        case "4":
//                4 -> undoes the last not-undone command of type 1 or 2 and returns the text to the state before that operation
            doCommand(commandStack.pop(), sb, commandStack, false);
            break;
    }
}

private int[] getStartEndIndex(StringBuilder sb, int count) {
    int endExclusive = sb.length();
    int start = endExclusive - count;
    if (start < 0) start = 0;

    return new int[]{start, endExclusive};
}
