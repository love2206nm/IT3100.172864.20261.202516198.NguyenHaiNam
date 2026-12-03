package hust.soict.dsai.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main(String[] args) {
        String filename = (args.length > 0) ? args[0] : "test.exe";
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
        } catch (IOException e) {
            System.out.println("File not found (" + filename + "), using generated 100KB byte array.");
            inputBytes = new byte[100_000];
            for (int i = 0; i < inputBytes.length; i++) {
                inputBytes[i] = (byte) ('A' + (i % 26));
            }
        }

        startTime = System.currentTimeMillis();
        StringBuffer outputStringBuffer = new StringBuffer();
        for (byte b : inputBytes) {
            outputStringBuffer.append((char) b);
        }
        String outputString = outputStringBuffer.toString();
        endTime = System.currentTimeMillis();
        System.out.println("NoGarbage (StringBuffer): " + (endTime - startTime) + " ms (length=" + outputString.length() + ")");
    }
}
