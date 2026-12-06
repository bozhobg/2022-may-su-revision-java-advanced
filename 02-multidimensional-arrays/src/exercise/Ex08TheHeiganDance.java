void main() {
    final int PLAGUE_CLOUD_DAMAGE = 3_500;
    final int ERUPTION_DAMAGE = 6_000;
    final double PLAYER_DAMAGE = Double.parseDouble(IO.readln());

    double heiganHealth = 3_000_000;
    int playerHealth = 18_500;

//    cloud -> playerAttack -> nextSpell

    boolean[][] attacked = new boolean[15][15];
    int[] playerPosition = {7, 7};

    String[] command;

    do {
//        {spell} {row} {col}
        command = IO.readln().split("\\s+");

        String spell = command[0];
        int attackRow = Integer.parseInt(command[1]);
        int attackCol = Integer.parseInt(command[2]);

        if (attacked[playerPosition[0]][playerPosition[1]]) {
            playerHealth -= PLAGUE_CLOUD_DAMAGE;

            if (playerHealth <= 0) {
                command[0] = "Cloud";
            }
        }

        heiganHealth -= PLAYER_DAMAGE;
        if (heiganHealth <= 0 || playerHealth <= 0) break;

        attacked = getNewlyAttackedCells(attackRow, attackCol);

        switch (spell) {
            case "Cloud":
                playerPosition = movePlayer(attacked, playerPosition);
                if (attacked[playerPosition[0]][playerPosition[1]]) playerHealth -= PLAGUE_CLOUD_DAMAGE;
                break;

            case "Eruption":
                playerPosition = movePlayer(attacked, playerPosition);
                if (attacked[playerPosition[0]][playerPosition[1]]) playerHealth -= ERUPTION_DAMAGE;
                attacked = new boolean[15][15];
                break;
        }

    } while (heiganHealth > 0 && playerHealth > 0);


    printFinalOutput(heiganHealth, playerHealth, command[0], playerPosition);
}

private void printFinalOutput(double heiganHealth, int playerHealth, String spell, int[] playerPosition) {
    if (heiganHealth <= 0) {
        IO.println("Heigan: Defeated!");
    } else {
        IO.println("Heigan: %.2f".formatted(heiganHealth));
    }

    if (playerHealth <= 0) {
        if ("Cloud".equals(spell)) spell = "Plague " + spell;
        IO.println("Player: Killed by %s".formatted(spell));
    } else {
        IO.println("Player: %d".formatted(playerHealth));
    }

    IO.println("Final position: %d, %d".formatted(playerPosition[0], playerPosition[1]));
}

private int[] movePlayer(boolean[][] attackedCells, int[] playerPosition) {
//    if attacked up -> right -> down -> left, until not under attack if no possible move stays in place and takes damage
    int row = playerPosition[0];
    int col = playerPosition[1];
    if (!attackedCells[row][col]) return playerPosition;

    if (row - 1 >= 0 && !attackedCells[row - 1][col]) {
        return new int[]{row - 1, col};

    } else if (col + 1 < attackedCells[row].length && !attackedCells[row][col + 1]) {
        return new int[]{row, col + 1};

    } else if (row + 1 < attackedCells.length && !attackedCells[row + 1][col]) {
        return new int[]{row + 1, col};

    } else if (col - 1 >= 0 && !attackedCells[row][col - 1]) {
        return new int[]{row, col - 1};

    } else {
        return playerPosition;
    }
}

private boolean[][] getNewlyAttackedCells(int row, int col) {
    boolean[][] newlyAttacked = new boolean[15][15];

    for (int r = row - 1; r <= row + 1; r++) {
        if (r < 0 || r >= newlyAttacked.length) continue;

        for (int c = col - 1; c <= col + 1; c++) {
            if (c < 0 || c >= newlyAttacked[r].length) continue;
            newlyAttacked[r][c] = true;
        }
    }

    return newlyAttacked;
}

private void markAttackedCells(boolean[][] attacked, int row, int col) {
//    method to mark taking into account previously attacked cells
    for (int r = row - 1; r <= row + 1; r++) {
        if (r < 0 || r >= attacked.length) continue;

        for (int c = col - 1; c <= col + 1; c++) {
            if (c < 0 || c >= attacked[r].length) continue;
            attacked[r][c] = true;
        }
    }
}

