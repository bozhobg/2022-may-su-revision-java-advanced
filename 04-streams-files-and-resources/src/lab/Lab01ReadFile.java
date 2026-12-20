void main() {
    String path = "src/inputs/input1.txt";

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