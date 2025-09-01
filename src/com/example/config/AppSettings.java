package com.example.config;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * FAULTY "Singleton": public constructor, getInstance() returns a NEW instance each time,
 * not thread-safe, reload allowed anytime, mutable global state, reflection+serialization-friendly.
 */
public class AppSettings implements Serializable {
    private final Properties props = new Properties();

    private static final long Id = 1L;

    private static AppSettings instance;

    private boolean isInstanceCreated = false;

    private AppSettings() {
        if (isInstanceCreated) {
                throw new IllegalStateException("Instance already created!");
        }
        isInstanceCreated = true;
    } // should not be public for true singleton

    public static AppSettings getInstance() {
        if(instance == null) {
            synchronized (AppSettings.class) {
                if(instance == null) {
                    instance = new AppSettings();
                }
            }
        }
        return instance;
    }

    public void loadFromFile(Path file) {
        try (InputStream in = Files.newInputStream(file)) {
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
}
