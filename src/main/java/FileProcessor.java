/**
 * Handles all file and URL input/output operations.
 * Processes content line-by-line for memory efficiency with large files.
 * 
 * Key Features:
 * - Supports both local file paths and remote URLs
 * - Line-by-line streaming processing (handles files of any size)
 * - Automatic source type detection
 * - Progress indicators for large file operations
 * 
 * Uses standard Java I/O - NO Collections Framework for data storage.
 * 
 */

import java.io.*;
import java.net.*;


public class FileProcessor {
    
    private static final int PROGRESS_INTERVAL = 100; // Show progress every N lines
    
    /**
     * Processes input from file or URL, applies cipher operation, writes output.
     * 
     * This method:
     * 1. Determines source type (file vs URL)
     * 2. Opens appropriate input stream
     * 3. Processes line-by-line for memory efficiency
     * 4. Applies encryption or decryption
     * 5. Writes results to output file
     * 
     * @param source File path or URL string
     * @param outputFile Name of output file to create
     * @param engine CipherEngine instance for encryption/decryption
     * @param encrypt True for encryption, false for decryption
     * @throws IOException if file/network operations fail
     * @throws URISyntaxException 
     */
    public void processInput(String source, String outputFile, CipherEngine engine, boolean encrypt) 
            throws IOException, URISyntaxException {
        
        BufferedReader reader = null;
        BufferedWriter writer = null;
        
        try {
            // Create appropriate reader based on source type
            reader = createReader(source);
            
            // Create output writer
            writer = new BufferedWriter(new FileWriter(outputFile));
            
            // Process input line-by-line
            String line;
            int lineCount = 0;
            
            System.out.println("\nProcessing input...");
            
            // Read and process each line individually
            // This approach handles large files without loading entire file into memory
            while ((line = reader.readLine()) != null) {
                lineCount++;
                
                // Apply cipher operation
                String processed;
                if (encrypt) {
                    processed = engine.encrypt(line);
                } else {
                    processed = engine.decrypt(line);
                }
                
                // Write processed line to output
                writer.write(processed);
                writer.newLine();
                
                // Display progress indicator for large files
                if (lineCount % PROGRESS_INTERVAL == 0) {
                    System.out.print(".");
                    System.out.flush();
                }
            }
            
            // Final status
            System.out.println();
            System.out.println("Processed " + lineCount + " lines.");
            
        } finally {
            // Always close resources, even if exception occurs
            
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Warning: Failed to close input reader");
                }
            }
            
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.err.println("Warning: Failed to close output writer");
                }
            }
        }
    }
    
    /**
     * Creates appropriate BufferedReader based on source type.
     * Automatically detects whether source is a URL or file path.
     * 
     * URL Detection: Checks for http:// or https://
     * 
     * @param source File path or URL string
     * @return BufferedReader for the input source
     * @throws IOException if source cannot be opened
     * @throws URISyntaxException 
     */
    private BufferedReader createReader(String source) throws IOException, URISyntaxException {
        
        // Check if source is a URL (starts with http:// or https://)
        String lowerSource = source.toLowerCase();
        
        if (lowerSource.startsWith("http://") || lowerSource.startsWith("https://")) {
            // Source is a URL - create network reader
            return createURLReader(source);
        } else {
            // Source is a file path - create file reader
            return createFileReader(source);
        }
    }
    
    /**
     * Creates a BufferedReader for a URL source.
     * Opens network connection and wraps input stream.
     * 
     * @param urlString URL to read from
     * @return BufferedReader for URL content
     * @throws IOException if URL is invalid or connection fails
     * @throws URISyntaxException 
     */
    private BufferedReader createURLReader(String urlString) throws IOException, URISyntaxException {
        try {
        	// Convert String to URI, then to URL
        	URL url = new URI(urlString).toURL();
            
            // Open connection
            URLConnection connection = url.openConnection();
            
            // Set timeout to prevent hanging on slow connections
            connection.setConnectTimeout(10000); // 10 seconds
            connection.setReadTimeout(10000);    // 10 seconds
            
            // Get input stream
            InputStream inputStream = connection.getInputStream();
            
            // Wrap in BufferedReader for line-by-line reading
            return new BufferedReader(new InputStreamReader(inputStream));
            
        } catch (MalformedURLException e) {
            throw new IOException("Invalid URL format: " + urlString, e);
        } catch (IOException e) {
            throw new IOException("Failed to connect to URL: " + urlString, e);
        }
    }
    
    /**
     * Creates a BufferedReader for a file source.
     * Validates file exists before opening.
     * 
     * @param filepath Path to file
     * @return BufferedReader for file content
     * @throws IOException if file doesn't exist or cannot be read
     */
    private BufferedReader createFileReader(String filepath) throws IOException {
        // Create File object
        File file = new File(filepath);
        
        // Validate file exists
        if (!file.exists()) {
            throw new FileNotFoundException("File not found: " + filepath);
        }
        
        // Validate it's actually a file (not a directory)
        if (!file.isFile()) {
            throw new IOException("Path is not a file: " + filepath);
        }
        
        // Validate file is readable
        if (!file.canRead()) {
            throw new IOException("File cannot be read (permission denied): " + filepath);
        }
        
        // Create and return buffered reader
        return new BufferedReader(new FileReader(file));
    }
    
    /**
     * Validates that output file can be written.
     * Checks directory permissions and existing file status.
     * 
     * @param outputPath Path to output file
     * @return true if output file can be written
     */
    public boolean validateOutputPath(String outputPath) {
        try {
            File outputFile = new File(outputPath);
            
            // Check if parent directory exists and is writable
            File parentDir = outputFile.getParentFile();
            
            if (parentDir != null && !parentDir.exists()) {
                return false;
            }
            
            // If file exists, check if it's writable
            if (outputFile.exists()) {
                return outputFile.canWrite();
            }
            
            return true;
            
        } catch (Exception e) {
            return false;
        }
    }
}