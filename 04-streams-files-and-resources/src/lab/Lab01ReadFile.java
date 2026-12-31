import utils.PathFormatters;

void main() {
    final String path = PathFormatters.LAB_INPUT_PATH_FORMAT.formatted(1);

    try (FileInputStream in = new FileInputStream(path)) {
        int oneByte = in.read();

        while (oneByte >= 0) {
            IO.print(Integer.toBinaryString(oneByte));
            oneByte = in.read();
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}