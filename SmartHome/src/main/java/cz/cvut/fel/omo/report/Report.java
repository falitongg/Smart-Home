package cz.cvut.fel.omo.report;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public abstract class Report {
    public abstract String generateReport();
    /**
     * Writes report to text file.
     */
    public void writeToFile(String fileName) {
        try {
            Path reportsDir = Path.of("reports");
            Files.createDirectories(reportsDir);

            Path filePath = reportsDir.resolve(fileName);
            Files.writeString(filePath, generateReport());

        } catch (IOException e) {
            throw new RuntimeException("Failed to write report: " + fileName, e);
        }
    }
}
