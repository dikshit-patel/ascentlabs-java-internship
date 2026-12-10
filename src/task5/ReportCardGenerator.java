package task5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReportCardGenerator {

    private static final String DEFAULT_INPUT_PATH = "src/task5/students.txt";
    private static final String DEFAULT_OUTPUT_PATH = "src/task5/report_card.txt";
    private static final double MAX_MARKS_PER_SUBJECT = 100.0;

    public static void main(String[] args) {
        System.out.println("=== Report Card Generator ===");

        Path inputPath;
        Path outputPath;

        if (args.length >= 2) {
            inputPath = Path.of(args[0]);
            outputPath = Path.of(args[1]);
        } else {
            try (Scanner scanner = new Scanner(System.in)) {
                inputPath = promptPath(scanner, "Enter input file path", DEFAULT_INPUT_PATH);
                outputPath = promptPath(scanner, "Enter output file path", DEFAULT_OUTPUT_PATH);
            }
        }

        List<StudentResult> results = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        if (!readStudents(inputPath, results, warnings)) {
            return;
        }

        String report = formatReport(inputPath, results, warnings);
        if (!writeReport(outputPath, report)) {
            return;
        }

        System.out.println("\n" + report);
        System.out.println("Report saved to: " + outputPath.toAbsolutePath());
    }

    private static Path promptPath(Scanner scanner, String label, String defaultValue) {
        System.out.printf("%s [default: %s]: ", label, defaultValue);
        if (!scanner.hasNextLine()) {
            return Path.of(defaultValue);
        }
        String entered = scanner.nextLine().trim();
        return Path.of(entered.isEmpty() ? defaultValue : entered);
    }

    private static boolean readStudents(Path inputPath, List<StudentResult> results, List<String> warnings) {
        if (!Files.exists(inputPath)) {
            System.out.println("Error: Input file not found at '" + inputPath + "'. Please check the path and try again.");
            return false;
        }
        if (Files.isDirectory(inputPath)) {
            System.out.println("Error: '" + inputPath + "' is a directory, not a readable text file.");
            return false;
        }

        try (BufferedReader reader = Files.newBufferedReader(inputPath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }

                try {
                    results.add(parseStudentLine(trimmed));
                } catch (IllegalArgumentException e) {
                    warnings.add("Line " + lineNumber + " skipped (" + trimmed + "): " + e.getMessage());
                }
            }
            return true;
        } catch (NoSuchFileException e) {
            System.out.println("Error: Input file does not exist: " + inputPath);
            return false;
        } catch (IOException e) {
            System.out.println("Error reading input file '" + inputPath + "': " + e.getMessage());
            return false;
        }
    }

    private static StudentResult parseStudentLine(String line) {
        String[] parts = line.split(",");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Expected 'Name, mark1, mark2, ...'");
        }

        String name = parts[0].trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Student name is missing");
        }

        List<Double> marks = new ArrayList<>();
        double total = 0;

        for (int i = 1; i < parts.length; i++) {
            String token = parts[i].trim();
            if (token.isEmpty()) {
                throw new IllegalArgumentException("Empty mark value at column " + (i + 1));
            }

            double mark;
            try {
                mark = Double.parseDouble(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number '" + token + "'");
            }

            if (!Double.isFinite(mark) || mark < 0 || mark > MAX_MARKS_PER_SUBJECT) {
                throw new IllegalArgumentException("Mark '" + token + "' must be between 0 and 100");
            }

            marks.add(mark);
            total += mark;
        }

        double maxTotal = marks.size() * MAX_MARKS_PER_SUBJECT;
        double percentage = (total / maxTotal) * 100.0;
        String grade = calculateGrade(percentage);

        return new StudentResult(name, marks, total, maxTotal, percentage, grade);
    }

    private static String calculateGrade(double percentage) {
        if (percentage >= 90.0) {
            return "A+";
        }
        if (percentage >= 80.0) {
            return "A";
        }
        if (percentage >= 70.0) {
            return "B";
        }
        if (percentage >= 60.0) {
            return "C";
        }
        if (percentage >= 50.0) {
            return "D";
        }
        return "F";
    }

    private static String formatReport(Path inputPath, List<StudentResult> results, List<String> warnings) {
        StringBuilder sb = new StringBuilder();
        sb.append("=======================================================================\n");
        sb.append("                         STUDENT REPORT CARD                           \n");
        sb.append("=======================================================================\n");
        sb.append("Source File : ").append(inputPath).append("\n\n");

        if (results.isEmpty()) {
            sb.append("No valid student records found.\n");
        } else {
            sb.append(String.format("%-20s %-10s %-16s %-12s %-6s%n",
                    "Student Name", "Subjects", "Total Marks", "Percentage", "Grade"));
            sb.append("-----------------------------------------------------------------------\n");

            double percentageSum = 0;
            StudentResult topStudent = results.get(0);

            for (StudentResult student : results) {
                percentageSum += student.getPercentage();
                if (student.getPercentage() > topStudent.getPercentage()) {
                    topStudent = student;
                }

                String marksSummary = String.format("%.1f / %.0f", student.getTotal(), student.getMaxTotal());
                String percentageSummary = String.format("%.2f%%", student.getPercentage());
                sb.append(String.format("%-20s %-10d %-16s %-12s %-6s%n",
                        student.getName(),
                        student.getMarks().size(),
                        marksSummary,
                        percentageSummary,
                        student.getGrade()));
            }

            sb.append("-----------------------------------------------------------------------\n");
            sb.append(String.format("Valid Students : %d%n", results.size()));
            sb.append(String.format("Class Average  : %.2f%%%n", percentageSum / results.size()));
            sb.append(String.format("Top Performer  : %s (%.2f%%, Grade %s)%n",
                    topStudent.getName(), topStudent.getPercentage(), topStudent.getGrade()));
        }

        if (!warnings.isEmpty()) {
            sb.append("\nSkipped / Invalid Entries (").append(warnings.size()).append("):\n");
            for (String warning : warnings) {
                sb.append(" - ").append(warning).append("\n");
            }
        }

        return sb.toString();
    }

    private static boolean writeReport(Path outputPath, String report) {
        try {
            Path parent = outputPath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
                writer.write(report);
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error writing report to '" + outputPath + "': " + e.getMessage());
            return false;
        }
    }
}
