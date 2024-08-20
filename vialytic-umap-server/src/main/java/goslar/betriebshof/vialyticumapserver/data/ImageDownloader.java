package goslar.betriebshof.vialyticumapserver.data;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ImageDownloader {
    public static void downloadImage(String imageUrl, String destinationFile) throws IOException {
        URL url = new URL(imageUrl);
        try (InputStream in = url.openStream()) {
            Files.copy(in, Paths.get(destinationFile));
        }
    }

    public static void main(String[] args) {
        String imageUrl = "https://app.vialytics.com/gw/file-manager/v1/public/file/frame_000693_91F3A46F-1592-4CA5-A5F0-C75744EEE511.jpg?fp=NTA0YmM5OWFlM2I3MzJmNmIyMGE3ZGMyMTc2MjRlN2JhNzQ3MWQzZTY4OGRmZjkwYWI4NTlmYWNkZGE3MWFlNGY5MjY0MjljZDZkZDc5ZWY2ODRkYjVjODgzYTA0Y2JiN2E1YWY4ZWRkMDQzNThiYzBjZGRjOGU1NmVmNmUzOTU4NGU5ZjU5YzE3MTA4Y2ZmN2FkYmMxY2E3NTBjY2Q0Zjg5YzlkZGNjZDFmZmUzMjgwMDJiNDE3MDU3MTI4ZjBmZDJmZGQ3YjAwZmQzNzA2N2VmZmRiNDkyOGUxZDBlYmRiMDIzNWE0MWVlMGE2MTUyMWFiYmIxZmQ1YzgyNjU2NDk1OWQyZTMwOGRjNmFkY2I5NWQ4ZGE0ODEwODUwZjNjZDQwMDQ3YTkxMGY1NzM4ZmU0MDYyMjZiNGZmMGVhZTQ=\n";
        String destinationFile = "C:\\Users\\nantke\\Documents\\MyProjects\\vialytic-umap-server\\src\\main\\java\\goslar\\betriebshof\\vialyticumapserver\\data\\image.jpg";

        try {
            downloadImage(imageUrl, destinationFile);
            System.out.println("Image downloaded to " + destinationFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

