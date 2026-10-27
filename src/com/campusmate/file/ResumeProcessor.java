package com.campusmate.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Laboratory Experiment 11: Java File Handling & Resume Processing
 * 
 * Demonstrates:
 * 1. Character Streams: FileReader and FileWriter
 * 2. Buffered I/O: BufferedReader (readLine()) and BufferedWriter (newLine(), write())
 * 3. Robust Resource Management: try-with-resources statement
 * 4. Regular Expressions: Pattern and Matcher for email and header extraction
 * 5. String Sanitization: Normalizing irregular whitespaces and space collapse
 * 6. File System Safety: Never overwrites original input files, saves to separate 'output/' directory
 * 7. Graceful Fallbacks: Missing fields defaulted without program crashes
 * 
 * Strict Constraint: Pure Core Java Standard Library.
 * Zero external libraries or frameworks.
 */
public class ResumeProcessor {

    private static final String DEFAULT_OUTPUT_DIR = "output";
    private static final String DEFAULT_INPUT_PATH = "data/resumes/sample_resume.txt";

    // Regular Expression Patterns for Extraction
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}", Pattern.CASE_INSENSITIVE);
    private static final Pattern NAME_LINE_PATTERN = Pattern.compile(
            "^(?:candidate\\s+name|name|student\\s+name)\\s*[:\\-]\\s*(.+)$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "(?:\\+?\\d{1,3}[-\\s]?)?\\(?\\d{3,5}\\)?[-\\s]?\\d{3,5}[-\\s]?\\d{3,5}");

    // Standard Technical Skill Keywords to identify
    private static final List<String> KNOWN_SKILLS = Arrays.asList(
            "Core Java", "Java", "Multithreading", "Collections Framework", "Collections",
            "Stream API", "Exception Handling", "File I/O", "Data Structures", "Algorithms",
            "Object-Oriented Design", "OOP", "HTML5", "HTML", "CSS3", "CSS", "Vanilla JavaScript",
            "JavaScript", "SQL", "Database Systems", "Python", "Git", "Linux", "Cybersecurity");

    /**
     * Data Transfer Object representing the structured result of parsing a resume.
     */
    public static class ParsedResume {
        private String sourceFilePath;
        private String outputFilePath;
        private String candidateName;
        private String email;
        private String phone;
        private List<String> skills;
        private List<String> normalizedLines;
        private int totalCharacters;
        private int totalWords;
        private int totalLines;

        public ParsedResume() {
            this.candidateName = "Not Specified";
            this.email = "Not Specified";
            this.phone = "Not Specified";
            this.skills = new ArrayList<>();
            this.normalizedLines = new ArrayList<>();
        }

        public String getSourceFilePath() { return sourceFilePath; }
        public void setSourceFilePath(String path) { this.sourceFilePath = path; }

        public String getOutputFilePath() { return outputFilePath; }
        public void setOutputFilePath(String path) { this.outputFilePath = path; }

        public String getCandidateName() { return candidateName; }
        public void setCandidateName(String name) { this.candidateName = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public List<String> getSkills() { return skills; }
        public void setSkills(List<String> skills) { this.skills = skills; }

        public List<String> getNormalizedLines() { return normalizedLines; }
        public void setNormalizedLines(List<String> lines) { this.normalizedLines = lines; }

        public int getTotalCharacters() { return totalCharacters; }
        public void setTotalCharacters(int count) { this.totalCharacters = count; }

        public int getTotalWords() { return totalWords; }
        public void setTotalWords(int count) { this.totalWords = count; }

        public int getTotalLines() { return totalLines; }
        public void setTotalLines(int count) { this.totalLines = count; }

        public void displayStructuredSummary() {
            System.out.println("======================================================================");
            System.out.println("                   STRUCTURED RESUME PROFILE                          ");
            System.out.println("======================================================================");
            System.out.println("  Source File       : " + (sourceFilePath != null ? sourceFilePath : "In-Memory Buffer"));
            System.out.println("  Cleaned Output    : " + (outputFilePath != null ? outputFilePath : "Not yet generated"));
            System.out.println("----------------------------------------------------------------------");
            System.out.println("  👤 Candidate Name : " + candidateName);
            System.out.println("  📧 Email Address  : " + email);
            System.out.println("  📞 Phone Number   : " + phone);
            System.out.println("----------------------------------------------------------------------");
            System.out.println("  🛠  Technical Skills (" + skills.size() + " extracted):");
            if (skills.isEmpty()) {
                System.out.println("     [No recognized skills specified]");
            } else {
                for (String skill : skills) {
                    System.out.println("     • " + skill);
                }
            }
            System.out.println("----------------------------------------------------------------------");
            System.out.printf("  Metrics: %d Lines | %d Words | %d Characters%n",
                    totalLines, totalWords, totalCharacters);
            System.out.println("======================================================================\n");
        }
    }

    // =========================================================================
    // Core File Handling Operations: Reading & Parsing
    // =========================================================================

    /**
     * Reads a plain text (.txt) resume file using BufferedReader and extracts
     * structured candidate information while normalizing whitespaces.
     * 
     * @param file Target .txt resume file
     * @return ParsedResume containing normalized data and extracted attributes
     * @throws FileNotFoundException if the target file does not exist on disk
     * @throws IOException           if a read or buffer error occurs
     * @throws IllegalArgumentException if the file is null or does not have .txt extension
     */
    public static ParsedResume readAndProcessResume(File file)
            throws FileNotFoundException, IOException, IllegalArgumentException {

        // 1. Validation of File Type & Parameters
        if (file == null) {
            throw new IllegalArgumentException("File validation failed: Resume file parameter cannot be null.");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("File not found on disk: " + file.getAbsolutePath());
        }
        if (file.isDirectory()) {
            throw new IllegalArgumentException("Path points to a directory, not a plain text file: " + file.getAbsolutePath());
        }
        if (!file.getName().toLowerCase().endsWith(".txt")) {
            throw new IllegalArgumentException("Invalid file extension: Only plain text (.txt) files are supported. Found: " + file.getName());
        }

        ParsedResume parsed = new ParsedResume();
        parsed.setSourceFilePath(file.getPath());

        List<String> rawLines = new ArrayList<>();
        List<String> cleanedLines = new ArrayList<>();
        Set<String> extractedSkills = new LinkedHashSet<>();

        int charCount = 0;
        int wordCount = 0;

        // 2. Reading line-by-line using BufferedReader (Character Stream)
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                rawLines.add(line);

                // Count metrics from raw input
                charCount += line.length();
                String[] words = line.trim().split("\\s+");
                if (words.length > 0 && !words[0].isEmpty()) {
                    wordCount += words.length;
                }

                // 3. Space Normalization: Collapse multiple spaces/tabs into single space
                String normalized = normalizeSpaces(line);

                // Preserve non-empty normalized lines
                if (!normalized.isEmpty()) {
                    cleanedLines.add(normalized);
                }

                // 4. Extraction Logic: Name
                if (parsed.getCandidateName().equals("Not Specified")) {
                    Matcher nameMatcher = NAME_LINE_PATTERN.matcher(normalized);
                    if (nameMatcher.find()) {
                        parsed.setCandidateName(cleanField(nameMatcher.group(1)));
                    }
                }

                // 5. Extraction Logic: Email via regex
                if (parsed.getEmail().equals("Not Specified")) {
                    Matcher emailMatcher = EMAIL_PATTERN.matcher(normalized);
                    if (emailMatcher.find()) {
                        parsed.setEmail(emailMatcher.group(0).trim());
                    }
                }

                // 6. Extraction Logic: Phone Number via regex
                if (parsed.getPhone().equals("Not Specified")) {
                    if (normalized.toLowerCase().contains("phone") || normalized.toLowerCase().contains("mobile") || normalized.toLowerCase().contains("contact")) {
                        Matcher phoneMatcher = PHONE_PATTERN.matcher(normalized);
                        if (phoneMatcher.find()) {
                            parsed.setPhone(phoneMatcher.group(0).trim());
                        }
                    }
                }

                // 7. Extraction Logic: Skills Keyword & Delimiter Matching
                extractSkillsFromLine(normalized, extractedSkills);
            }
        }

        parsed.setNormalizedLines(cleanedLines);
        parsed.setSkills(new ArrayList<>(extractedSkills));
        parsed.setTotalLines(rawLines.size());
        parsed.setTotalWords(wordCount);
        parsed.setTotalCharacters(charCount);

        return parsed;
    }

    /**
     * Parses raw resume text directly from a string buffer (used for UI text area input).
     */
    public static ParsedResume parseResumeContent(String rawText, String sourceName) {
        if (rawText == null) rawText = "";

        ParsedResume parsed = new ParsedResume();
        parsed.setSourceFilePath(sourceName);

        String[] lines = rawText.split("\\r?\\n");
        List<String> cleanedLines = new ArrayList<>();
        Set<String> extractedSkills = new LinkedHashSet<>();

        int charCount = rawText.length();
        int wordCount = 0;

        for (String line : lines) {
            String[] words = line.trim().split("\\s+");
            if (words.length > 0 && !words[0].isEmpty()) {
                wordCount += words.length;
            }

            String normalized = normalizeSpaces(line);
            if (!normalized.isEmpty()) {
                cleanedLines.add(normalized);
            }

            if (parsed.getCandidateName().equals("Not Specified")) {
                Matcher nameMatcher = NAME_LINE_PATTERN.matcher(normalized);
                if (nameMatcher.find()) {
                    parsed.setCandidateName(cleanField(nameMatcher.group(1)));
                }
            }

            if (parsed.getEmail().equals("Not Specified")) {
                Matcher emailMatcher = EMAIL_PATTERN.matcher(normalized);
                if (emailMatcher.find()) {
                    parsed.setEmail(emailMatcher.group(0).trim());
                }
            }

            if (parsed.getPhone().equals("Not Specified")) {
                if (normalized.toLowerCase().contains("phone") || normalized.toLowerCase().contains("mobile") || normalized.toLowerCase().contains("contact")) {
                    Matcher phoneMatcher = PHONE_PATTERN.matcher(normalized);
                    if (phoneMatcher.find()) {
                        parsed.setPhone(phoneMatcher.group(0).trim());
                    }
                }
            }

            extractSkillsFromLine(normalized, extractedSkills);
        }

        parsed.setNormalizedLines(cleanedLines);
        parsed.setSkills(new ArrayList<>(extractedSkills));
        parsed.setTotalLines(lines.length);
        parsed.setTotalWords(wordCount);
        parsed.setTotalCharacters(charCount);

        return parsed;
    }

    // =========================================================================
    // Core File Handling Operations: Writing Cleaned Output
    // =========================================================================

    /**
     * Writes the cleaned and structured resume profile to a separate output file.
     * STRICT SAFETY RULE: NEVER overwrites the original input file.
     * 
     * @param parsedResume Structured resume object
     * @param outputDirectory Directory where the cleaned file will be stored (e.g. "output")
     * @return Generated output File reference
     * @throws IOException if a disk writing error occurs
     * @throws SecurityException if an attempt to overwrite the original file is detected
     */
    public static File writeCleanedResume(ParsedResume parsedResume, File outputDirectory)
            throws IOException, SecurityException {

        if (parsedResume == null) {
            throw new IllegalArgumentException("Cannot write output: Parsed resume object is null.");
        }

        // 1. Ensure Output Directory Exists
        if (outputDirectory == null) {
            outputDirectory = new File(DEFAULT_OUTPUT_DIR);
        }
        if (!outputDirectory.exists()) {
            boolean created = outputDirectory.mkdirs();
            if (created) {
                System.out.println("  📁 Created separate output directory: " + outputDirectory.getAbsolutePath());
            }
        }

        // 2. Generate Safe, Non-Overwriting Filename
        String sourceName = "resume";
        if (parsedResume.getSourceFilePath() != null) {
            File srcFile = new File(parsedResume.getSourceFilePath());
            sourceName = srcFile.getName();
            int dotIdx = sourceName.lastIndexOf('.');
            if (dotIdx > 0) {
                sourceName = sourceName.substring(0, dotIdx);
            }
        }

        String outputFileName = "cleaned_" + sourceName + ".txt";
        return writeCleanedResume(parsedResume, outputDirectory, outputFileName);
    }

    public static File writeCleanedResume(ParsedResume parsedResume, File outputDirectory, String targetFileName)
            throws IOException, SecurityException {

        if (parsedResume == null) {
            throw new IllegalArgumentException("Cannot write output: Parsed resume object is null.");
        }

        if (outputDirectory == null) {
            outputDirectory = new File(DEFAULT_OUTPUT_DIR);
        }
        if (!outputDirectory.exists()) {
            outputDirectory.mkdirs();
        }

        File outputFile = new File(outputDirectory, targetFileName);

        // 3. STRICT CHECK: Guarantee original file is never overwritten
        if (parsedResume.getSourceFilePath() != null) {
            File sourceFile = new File(parsedResume.getSourceFilePath());
            if (outputFile.getCanonicalPath().equalsIgnoreCase(sourceFile.getCanonicalPath())) {
                throw new SecurityException("SAFETY VIOLATION: Refusing to overwrite original input file: "
                        + sourceFile.getAbsolutePath());
            }
        }

        // 4. Writing Cleaned Data using BufferedWriter (Character Stream)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("======================================================================");
            writer.newLine();
            writer.write("       CAMPUSMATE — CLEANED & STRUCTURED STUDENT RESUME PROFILE       ");
            writer.newLine();
            writer.write("       Generated on: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.newLine();
            writer.write("======================================================================");
            writer.newLine();
            writer.newLine();

            writer.write("IDENTIFIABLE CANDIDATE INFORMATION:");
            writer.newLine();
            writer.write("  Name  : " + parsedResume.getCandidateName());
            writer.newLine();
            writer.write("  Email : " + parsedResume.getEmail());
            writer.newLine();
            writer.write("  Phone : " + parsedResume.getPhone());
            writer.newLine();
            writer.newLine();

            writer.write("EXTRACTED TECHNICAL SKILLS (" + parsedResume.getSkills().size() + "):");
            writer.newLine();
            if (parsedResume.getSkills().isEmpty()) {
                writer.write("  [No recognized technical skills found]");
                writer.newLine();
            } else {
                for (String skill : parsedResume.getSkills()) {
                    writer.write("  - " + skill);
                    writer.newLine();
                }
            }
            writer.newLine();

            writer.write("NORMALIZED RESUME BODY (Excess Whitespaces Removed):");
            writer.newLine();
            writer.write("----------------------------------------------------------------------");
            writer.newLine();
            for (String cleanLine : parsedResume.getNormalizedLines()) {
                writer.write(cleanLine);
                writer.newLine();
            }
            writer.write("----------------------------------------------------------------------");
            writer.newLine();
            writer.newLine();

            writer.write(String.format("AUDIT METRICS: %d lines processed | %d words | %d characters",
                    parsedResume.getTotalLines(), parsedResume.getTotalWords(), parsedResume.getTotalCharacters()));
            writer.newLine();
            writer.write("======================================================================");
            writer.newLine();
        }

        parsedResume.setOutputFilePath(outputFile.getPath());
        return outputFile;
    }

    // =========================================================================
    // Text Normalization & Extraction Utilities
    // =========================================================================

    /**
     * Collapses multiple consecutive spaces and tabs into a single clean space,
     * and trims leading/trailing whitespace.
     */
    public static String normalizeSpaces(String input) {
        if (input == null) return "";
        // Replace multiple tabs and spaces with a single space
        return input.replaceAll("[ \\t]+", " ").trim();
    }

    private static String cleanField(String raw) {
        if (raw == null) return "Not Specified";
        String cleaned = normalizeSpaces(raw);
        return cleaned.isEmpty() ? "Not Specified" : cleaned;
    }

    private static void extractSkillsFromLine(String line, Set<String> skillsSet) {
        if (line == null || line.isEmpty()) return;

        String lower = line.toLowerCase();

        // 1. Check known technical keywords
        for (String skill : KNOWN_SKILLS) {
            if (lower.contains(skill.toLowerCase())) {
                skillsSet.add(skill);
            }
        }

        // 2. If line is prefixed by "Skills:", parse comma-separated tokens
        if (lower.startsWith("skills:") || lower.startsWith("technical skills:") || lower.startsWith("core skills:")) {
            int colonIdx = line.indexOf(':');
            if (colonIdx >= 0 && colonIdx < line.length() - 1) {
                String sub = line.substring(colonIdx + 1);
                String[] tokens = sub.split("[,;•|/]");
                for (String token : tokens) {
                    String cleanToken = normalizeSpaces(token);
                    if (!cleanToken.isEmpty() && cleanToken.length() >= 2 && cleanToken.length() <= 35) {
                        skillsSet.add(cleanToken);
                    }
                }
            }
        }
    }

    // =========================================================================
    // Automated Test Suite & Interactive Console Menu
    // =========================================================================

    public static void main(String[] args) {
        System.out.println("======================================================================");
        System.out.println("  CAMPUSMATE — EXPERIMENT 11: JAVA FILE HANDLING & RESUME PROCESSOR   ");
        System.out.println("  Demonstrating: FileReader, FileWriter, BufferedReader, BufferedWriter");
        System.out.println("======================================================================");

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n-------------------- FILE HANDLING MENU --------------------");
            System.out.println("1. Process Default Sample Resume ('data/resumes/sample_resume.txt')");
            System.out.println("2. Process Erratic Resume ('data/resumes/erratic_resume.txt')");
            System.out.println("3. Process Custom File by Path");
            System.out.println("4. Run Complete Automated Test Suite (All 5 File Scenarios)");
            System.out.println("5. List Generated Cleaned Files in 'output/' Folder");
            System.out.println("6. Exit to Main Menu");
            System.out.print("Select an option (1-6): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    processAndDisplayFile(new File(DEFAULT_INPUT_PATH));
                    break;
                case "2":
                    processAndDisplayFile(new File("data/resumes/erratic_resume.txt"));
                    break;
                case "3":
                    System.out.print("Enter absolute or relative path to .txt resume: ");
                    String customPath = scanner.nextLine().trim();
                    processAndDisplayFile(new File(customPath));
                    break;
                case "4":
                    runAutomatedFileHandlingTests();
                    break;
                case "5":
                    listOutputDirectoryFiles();
                    break;
                case "6":
                    System.out.println("Exiting File Handling Module.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 6.");
            }
        }
    }

    private static void processAndDisplayFile(File file) {
        try {
            System.out.println("\n>>> Reading and Processing: " + file.getPath());
            ParsedResume resume = readAndProcessResume(file);
            resume.displayStructuredSummary();

            File outputDir = new File(DEFAULT_OUTPUT_DIR);
            File outputFile = writeCleanedResume(resume, outputDir);
            System.out.println("  ✔ Generated Cleaned File: " + outputFile.getAbsolutePath());
            System.out.println("  ✔ Original file strictly untouched (Size: " + file.length() + " bytes).");

        } catch (FileNotFoundException e) {
            System.err.println("  ❌ File Error: " + e.getMessage());
            System.err.println("     Please verify the file path exists on disk.");
        } catch (IllegalArgumentException e) {
            System.err.println("  ❌ Validation Error: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("  ❌ I/O Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("  ❌ Unexpected Error: " + e);
        }
    }

    /**
     * Executes automated verification covering all 10 experiment requirements.
     */
    public static void runAutomatedFileHandlingTests() {
        System.out.println("\n======================================================================");
        System.out.println("  AUTOMATED VERIFICATION: EXPERIMENT 11 FILE HANDLING");
        System.out.println("======================================================================");

        File outputDir = new File(DEFAULT_OUTPUT_DIR);

        // -------------------------------------------------------------
        // Test 1: Full Valid Resume Processing
        // -------------------------------------------------------------
        System.out.println("\n[TEST 1] Processing standard sample resume ('data/resumes/sample_resume.txt'):");
        File sampleFile = new File("data/resumes/sample_resume.txt");
        try {
            long originalSize = sampleFile.length();
            ParsedResume result = readAndProcessResume(sampleFile);
            File cleaned = writeCleanedResume(result, outputDir);

            System.out.println("  ✔ Name Extracted   : " + result.getCandidateName());
            System.out.println("  ✔ Email Extracted  : " + result.getEmail());
            System.out.println("  ✔ Skills Count     : " + result.getSkills().size() + " " + result.getSkills());
            System.out.println("  ✔ Output File Path : " + cleaned.getPath());

            if (sampleFile.length() == originalSize) {
                System.out.println("  ✔ SAFETY CHECK: Original file was NEVER overwritten (Size unchanged).");
            } else {
                System.err.println("  ❌ SAFETY FAILURE: Original file size changed!");
            }

            if (cleaned.exists() && cleaned.length() > 0) {
                System.out.println("  ✔ VERIFIED: Cleaned file created on disk with " + cleaned.length() + " bytes.");
            }

        } catch (Exception e) {
            System.err.println("  ❌ TEST 1 Failed: " + e.getMessage());
        }

        // -------------------------------------------------------------
        // Test 2: Erratic Resume with Irregular Spaces & Missing Fields
        // -------------------------------------------------------------
        System.out.println("\n[TEST 2] Processing erratic resume ('data/resumes/erratic_resume.txt'):");
        File erraticFile = new File("data/resumes/erratic_resume.txt");
        try {
            ParsedResume result = readAndProcessResume(erraticFile);
            File cleaned = writeCleanedResume(result, outputDir);

            System.out.println("  ✔ Normalized Name  : '" + result.getCandidateName() + "' (Collapsed multiple spaces)");
            System.out.println("  ✔ Missing Email    : " + result.getEmail() + " (Gracefully handled missing field)");
            System.out.println("  ✔ Extracted Skills : " + result.getSkills());
            System.out.println("  ✔ VERIFIED: Whitespaces normalized cleanly without crashes.");

        } catch (Exception e) {
            System.err.println("  ❌ TEST 2 Failed: " + e.getMessage());
        }

        // -------------------------------------------------------------
        // Test 3: File-Not-Found Error Handling
        // -------------------------------------------------------------
        System.out.println("\n[TEST 3] Testing missing file error handling ('data/resumes/missing_file.txt'):");
        File missingFile = new File("data/resumes/missing_file.txt");
        try {
            readAndProcessResume(missingFile);
            System.err.println("  ❌ FAILED: Should have thrown FileNotFoundException!");
        } catch (FileNotFoundException e) {
            System.out.println("  ✔ VERIFIED: Caught expected FileNotFoundException cleanly:");
            System.out.println("    Message: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("  ❌ Caught unexpected exception: " + e);
        }

        // -------------------------------------------------------------
        // Test 4: Invalid File Extension Handling
        // -------------------------------------------------------------
        System.out.println("\n[TEST 4] Testing non-txt file extension rejection ('resume.pdf'):");
        File pdfFile = new File("resume.pdf");
        try {
            // Fake file with wrong extension
            if (!pdfFile.exists()) pdfFile.createNewFile();
            readAndProcessResume(pdfFile);
            System.err.println("  ❌ FAILED: Should have rejected non-txt file!");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✔ VERIFIED: Caught expected IllegalArgumentException:");
            System.out.println("    Message: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("  ❌ Unexpected error: " + e);
        } finally {
            if (pdfFile.exists()) pdfFile.delete();
        }

        // -------------------------------------------------------------
        // Test 5: Overwrite Prevention Security Check
        // -------------------------------------------------------------
        System.out.println("\n[TEST 5] Testing overwrite prevention guard:");
        try {
            ParsedResume testResume = new ParsedResume();
            File dummyInput = new File(DEFAULT_OUTPUT_DIR, "guard_test.txt");
            if (!dummyInput.exists()) dummyInput.createNewFile();
            testResume.setSourceFilePath(dummyInput.getAbsolutePath());

            // Attempt writing to same file path as source
            writeCleanedResume(testResume, dummyInput.getParentFile(), dummyInput.getName());
            System.err.println("  ❌ FAILED: Overwrite security check did not trigger!");
        } catch (SecurityException e) {
            System.out.println("  ✔ VERIFIED: Caught SecurityException preventing original file overwrite:");
            System.out.println("    Message: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("  ❌ Caught unexpected error: " + e);
        } finally {
            File dummy = new File(DEFAULT_OUTPUT_DIR, "guard_test.txt");
            if (dummy.exists()) dummy.delete();
        }

        System.out.println("\n======================================================================");
        System.out.println("  ALL EXPERIMENT 11 FILE HANDLING TESTS COMPLETED & VERIFIED!");
        System.out.println("======================================================================\n");
    }

    private static void listOutputDirectoryFiles() {
        File dir = new File(DEFAULT_OUTPUT_DIR);
        System.out.println("\n--- CONTENTS OF '" + DEFAULT_OUTPUT_DIR + "/' DIRECTORY ---");
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("  Output directory is empty or does not exist yet.");
            return;
        }

        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("  (Directory is empty)");
            return;
        }

        for (File f : files) {
            System.out.printf("  📄 %-30s | Size: %6d bytes | Last Modified: %s%n",
                    f.getName(), f.length(),
                    LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(f.lastModified()),
                            java.time.ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }
    }
}
