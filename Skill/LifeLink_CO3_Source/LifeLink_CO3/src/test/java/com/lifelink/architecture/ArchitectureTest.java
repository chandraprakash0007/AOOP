package com.lifelink.architecture;

import org.junit.jupiter.api.Test;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;
import static org.junit.jupiter.api.Assertions.*;

class ArchitectureTest {
    @Test void domainDoesNotImportInfrastructureOrWeb() throws Exception {
        Path root = Path.of("src/main/java/com/lifelink/domain");
        List<String> violations = new ArrayList<>();
        try (Stream<Path> files = Files.walk(root)) {
            for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                for (String line : Files.readAllLines(p)) {
                    String trimmed = line.trim();
                    if (trimmed.startsWith("import com.lifelink.infra")
                            || trimmed.startsWith("import org.springframework")
                            || trimmed.startsWith("import jakarta.servlet")) {
                        violations.add(p.getFileName() + " -> " + trimmed);
                    }
                }
            }
        }
        assertTrue(violations.isEmpty(), "Domain depends on infrastructure:
"
                + String.join("
", violations));
    }

    @Test void domainHasNoStaticMutableFields() throws Exception {
        Path root = Path.of("src/main/java/com/lifelink/domain");
        List<String> violations = new ArrayList<>();
        try (Stream<Path> files = Files.walk(root)) {
            for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                for (String line : Files.readAllLines(p)) {
                    String s = line.trim();
                    if (s.matches(".*\\bstatic\\b.*")
                            && !s.matches(".*\\bfinal\\b.*")
                            && s.matches(".*(private|public|protected).*;.*")) {
                        violations.add(p.getFileName() + " -> " + s);
                    }
                }
            }
        }
        assertTrue(violations.isEmpty(), "Static mutable state found:
"
                + String.join("
", violations));
    }
}
