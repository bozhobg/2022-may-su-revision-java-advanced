package playground;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class StandardIO {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String hello = bf.readLine();
        System.out.println(hello);
        System.err.println("Print Error");
    }
}