void main() {
    File location = new File("../../../2-java-advanced/temp/Files-and-Streams/");
    Deque<File> filesQueue = new ArrayDeque<>();
    int dirCounter = 0;
    filesQueue.offer(location);

    while (!filesQueue.isEmpty()) {
        dirCounter++;
        File current = filesQueue.poll();
        IO.println(current.getName());

        if (current.isDirectory()) {
            File[] files = current.listFiles();
            for (File f : files) {
                if (f.isDirectory()) filesQueue.offer(f);
            }
        }
    }

    IO.println(dirCounter + " folders");
}