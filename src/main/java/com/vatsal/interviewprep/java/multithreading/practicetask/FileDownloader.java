package com.vatsal.interviewprep.java.multithreading.practicetask;


import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.*;

// Holds downloaded chunk data
class FileChunk {
    final int index;
    final byte[] data;

    FileChunk(int index, byte[] data) {
        this.index = index;
        this.data = data;
    }
}

public class FileDownloader {
    private static final int CHUNK_SIZE = 1024 * 100; // 100 KB per chunk
    private static final int PRODUCERS = 4;
    private static final BlockingQueue<FileChunk> queue = new ArrayBlockingQueue<>(10);

    public static void main(String[] args) throws Exception {
        String fileURL = "https://speed.hetzner.de/1MB.bin"; // test file
        String outputFile = "downloaded_file.bin";

        // Step 1: Get file size
        HttpURLConnection conn = (HttpURLConnection) new URL(fileURL).openConnection();
        conn.setRequestMethod("HEAD");
        int fileSize = conn.getContentLength();
        conn.disconnect();
        System.out.println("File size: " + fileSize + " bytes");

        // Step 2: Start consumer (writer)
        Thread consumer = new Thread(() -> {
            try (RandomAccessFile raf = new RandomAccessFile(outputFile, "rw")) {
                while (true) {
                    FileChunk chunk = queue.take();
                    if (chunk.index == -1) break; // poison pill
                    raf.seek((long) chunk.index * CHUNK_SIZE);
                    raf.write(chunk.data);
                    System.out.println("Wrote chunk " + chunk.index);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        consumer.start();

        // Step 3: Start producers (downloaders)
        ExecutorService executor = Executors.newFixedThreadPool(PRODUCERS);
        int totalChunks = (int) Math.ceil(fileSize / (double) CHUNK_SIZE);

        for (int i = 0; i < totalChunks; i++) {
            final int chunkIndex = i;
            executor.submit(() -> {
                try {
                    int start = chunkIndex * CHUNK_SIZE;
                    int end = Math.min(fileSize - 1, start + CHUNK_SIZE - 1);

                    HttpURLConnection c = (HttpURLConnection) new URL(fileURL).openConnection();
                    c.setRequestProperty("Range", "bytes=" + start + "-" + end);

                    try (InputStream in = c.getInputStream();
                         ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
                        byte[] tmp = new byte[4096];
                        int n;
                        while ((n = in.read(tmp)) != -1) buffer.write(tmp, 0, n);

                        queue.put(new FileChunk(chunkIndex, buffer.toByteArray()));
                        System.out.println(Thread.currentThread().getName() +
                                " downloaded chunk " + chunkIndex);
                    }
                    c.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.HOURS);

        // Step 4: Poison pill to stop consumer
        queue.put(new FileChunk(-1, new byte[0]));
        consumer.join();

        System.out.println("Download complete: " + outputFile);
    }
}

