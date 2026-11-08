static class Robot {
    private String name;
    private long processingTime;
    private long remainingTime;

    Robot(String name, long processingTime) {
        this.name = name;
        this.processingTime = processingTime;
    }

    private String getName() {
        return this.name;
    }

    private long getProcessingTime() {
        return this.processingTime;
    }
}

void main() {
    List<Robot> robots = readRobots(IO.readln());
    LocalTime time = readTime(IO.readln());
    Deque<String> productsQueue = readProducts();
    long[] remainingTimes = new long[robots.size()];
    DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_TIME;


//    one product each second (time + 1)
    while (!productsQueue.isEmpty()) {
        time = time.plusSeconds(1L);

        String nextProduct = productsQueue.poll();
        boolean isProductStarted = false;

        for (int i = 0; i < remainingTimes.length; i++) {
            if (remainingTimes[i] == 0) {
//                ROB - detail [08:00:01]
                Robot robot = robots.get(i);
                IO.println("%s - %s [%s]".formatted(robot.getName(), nextProduct, formatter.format(time)));

                isProductStarted = true;
                remainingTimes[i] = robot.getProcessingTime();

                break;
            }
        }

        for (int i = 0; i < remainingTimes.length; i++) if (remainingTimes[i] > 0) remainingTimes[i]--;

        if (!isProductStarted) productsQueue.offer(nextProduct);
    }

}

private Deque<String> readProducts() {
    Deque<String> productsQueue = new ArrayDeque<>();
    String input = IO.readln();

    while (!"End".equals(input)) {
        productsQueue.offer(input);
        input = IO.readln();
    }

    return productsQueue;
}

private LocalTime readTime(String input) {
//    8:00:00
    int[] time = Arrays.stream(input.split(":"))
            .mapToInt(Integer::parseInt)
            .toArray();

    return LocalTime.of(time[0], time[1], time[2]);
}

private List<Robot> readRobots(String input) {
//    ROB-15;SS2-10;NX8000-3
    return Arrays.stream(input.split(";"))
            .map(e -> {
                String[] data = e.split("-");
                return new Robot(data[0], Long.parseLong(data[1]));
            })
            .toList();
}