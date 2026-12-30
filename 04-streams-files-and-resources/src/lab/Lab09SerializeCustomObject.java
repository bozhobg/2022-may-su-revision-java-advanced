import utils.PathFormatters;

static class Cube implements Serializable {
    String color;
    double width;
    double height;
    double depth;
}

void main() {
    Cube cube = new Cube();
    cube.color = "green";
    cube.width = 15.3;
    cube.height = 12.4;
    cube.depth = 3.0;

    Path outPath = Path.of("src", "outputs", "lab", "09-cube.txt");

    try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(outPath.toFile()))) {
        objectOutputStream.writeObject(cube);
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }

}