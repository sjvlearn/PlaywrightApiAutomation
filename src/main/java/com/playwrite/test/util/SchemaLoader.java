package com.playwrite.test.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SchemaLoader {

    public static String loadSchema(String fileName) {
        try {
            return Files.readString(
                    Path.of(
                            "src/main/java/resources/"
                                    + fileName
                    )
            );
        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load schema: " + fileName, e
            );
        }
    }
}