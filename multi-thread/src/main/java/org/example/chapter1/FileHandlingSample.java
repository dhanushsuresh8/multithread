package org.example.chapter1;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 1. Reading all the files in the ./src/main/resource
 * 2. Check if there are any new files in the ./src/main/resource, if any process the file with a new thread.
 * 3. The processor should hash each lines in the file and store it in ./src/main/output
 * 4.
 */
public class FileHandlingSample {
    public static void main(String[] args) {
        new Thread(new WorkerThread()).start();
    }
}

class WorkerThread implements Runnable {
    @Override
    public void run() {
        File inputDir = new File("./src/main/resources");
        Map<String, Boolean> fileMap = new HashMap<>();

        while (true) {
            File[] files = inputDir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if(!fileMap.containsKey(file.getName())) {
                        Thread t = new Thread(new ProcessThread(file));
                        t.setUncaughtExceptionHandler(new ExceptionHandler());
                        t.start();
                        fileMap.put(file.getName(), true);
                    }
                }
            }
            sleep();
        }
    }

    private void sleep() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}

class ExceptionHandler implements Thread.UncaughtExceptionHandler {

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        System.out.println("Exception handled " + e.getMessage());
    }
}

class ProcessThread implements Runnable {
    private final File file;
    private static final String OUTPUT_FILE = "./src/main/output/";

    public ProcessThread(File file) {
        this.file = file;
    }

    @Override
    public void run() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE+file.getName()));
            Files.lines(Path.of(file.getCanonicalPath()))
                    .map(this::hashString)
                    .map(line -> line + System.lineSeparator())
                    .forEach(el -> {
                        try {
                            writer.write(el);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String hashString(String input) {
        if (Objects.equals(input, "")){
            throw new RuntimeException("The input string is empty");
        }

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            // Convert bytes to hex
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing algorithm not found", e);
        }
    }
}


