package com.rc.boxunbox;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Copyfrom_multfiles {
    public static void main(String[] args) throws IOException {
        String file1 = "C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\vowels.java";
        String file2 = "C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\Unboxing.java";
        String outputFile = "C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\CombinedOutput.java";

        copyFilesToSingleFile(file1, file2, outputFile);
        System.out.println("Files combined successfully into: " + outputFile);
    }

    public static void copyFilesToSingleFile(String path1, String path2, String outputPath) throws IOException {
        try (FileInputStream fin1 = new FileInputStream(path1);
             FileInputStream fin2 = new FileInputStream(path2);
             FileOutputStream fout = new FileOutputStream(outputPath)) {

            // Copy content of first file
            copyStream(fin1, fout);

            // Optionally add a separator between files
            String separator = "\n\n// --------- Content from second file ---------\n\n";
            fout.write(separator.getBytes());

            // Copy content of second file
            copyStream(fin2, fout);
        }
    }

    private static void copyStream(FileInputStream fin, FileOutputStream fout) throws IOException {
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = fin.read(buffer)) != -1) {
            fout.write(buffer, 0, bytesRead);
        }
    }
}
