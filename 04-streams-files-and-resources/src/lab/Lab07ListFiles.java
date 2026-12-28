void main() {
    File location = new File("../../../2-java-advanced/temp/Files-and-Streams/");

    if (location.exists() && location.isDirectory()) {
        File[] files = location.listFiles();

        if (files != null) {
            IO.println(Arrays.stream(files)
                    .filter(File::isFile)
                    .map(f -> "%s: [%d]".formatted(f.getName(), f.length()))
                    .collect(Collectors.joining(System.lineSeparator()))
            );
        }
    }
}