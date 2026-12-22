import utils.OutputPathGenerator;

void main() {
//    TODO: verify output 1
    final int INPUT_POSTFIX = 1;
    final String INPUT_PATH = "src/inputs/input" + INPUT_POSTFIX + ".txt";
    final String OUTPUT_PATH = OutputPathGenerator.getOutputPathAsString(this.getClass(), INPUT_POSTFIX);

    try (InputStream in = new FileInputStream(INPUT_PATH);
         OutputStream out = new FileOutputStream(OUTPUT_PATH)
    ) {

        int oneByte;
        while ((oneByte = in.read()) >= 0) {
            String byteDigits = String.valueOf(oneByte);

            if (oneByte == 10 || oneByte == 32) {
                out.write(oneByte);
            } else {
                for (int i = 0; i < byteDigits.length(); i++) out.write(byteDigits.charAt(i));
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}