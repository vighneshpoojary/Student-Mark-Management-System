package com.example.studentmarks;

import java.awt.Desktop;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;

@SpringBootApplication
public class StudentMarkManagementApplication
        implements ApplicationListener<ApplicationReadyEvent> {

    private static final String APP_URL = "http://localhost:8080/";

    public static void main(String[] args) {
        SpringApplication.run(StudentMarkManagementApplication.class, args);
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {

        System.out.println("------------------------------------");
        System.out.println("Student Mark Management Started!");
        System.out.println("Opening application in Chrome...");
        System.out.println(APP_URL);
        System.out.println("------------------------------------");

        try {
            openChrome();
        } catch (Exception e) {
            System.out.println("Could not open Chrome automatically.");
            e.printStackTrace();
        }
    }

    private void openChrome() throws IOException {

        String programFiles = System.getenv("PROGRAMFILES");
        String programFilesX86 = System.getenv("PROGRAMFILES(X86)");
        String localAppData = System.getenv("LOCALAPPDATA");

        String[] chromePaths = {
            programFiles + "\\Google\\Chrome\\Application\\chrome.exe",
            programFilesX86 + "\\Google\\Chrome\\Application\\chrome.exe",
            localAppData + "\\Google\\Chrome\\Application\\chrome.exe"
        };

        for (String chromePath : chromePaths) {

            if (chromePath.startsWith("null")) {
                continue;
            }

            Path path = Path.of(chromePath);

            if (Files.exists(path)) {
                new ProcessBuilder(
                    path.toString(),
                    "--new-window",
                    APP_URL
                ).start();

                return;
            }
        }

        // Fallback: open the default browser.
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(
                java.net.URI.create(APP_URL)
            );
        } else {
            throw new IOException("No supported browser found.");
        }
    }
}