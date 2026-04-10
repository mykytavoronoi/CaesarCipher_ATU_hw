/**
 * 
 * Handles all user interaction through command-line interface.
 * Provides menu system for keyword entry, mode selection, and file specification.
 * 
 * This class is responsible for:
 * - Displaying menus and prompts
 * - Collecting user input
 * - Validating basic input format
 * - Providing feedback messages
 */

import java.io.*;

public class UserInterface {
    
    private BufferedReader reader;
    
    /**
     * Constructor initializes the input reader for CLI interaction.
     */
    public UserInterface() {
        this.reader = new BufferedReader(new InputStreamReader(System.in));
    }
    
    /**
     * Displays the application banner/welcome message.
     */
    public void displayBanner() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    FOUR-SQUARE CIPHER APPLICATION      ║");
        System.out.println("║     Object-Oriented Cryptography       ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }
    
    /**
     * Prompts user for cipher keywords.
     * Supports single or dual keyword configuration.
     * 
     * @return String array containing [keyword1, keyword2]
     * @throws IOException if input reading fails
     */
    public String[] getKeywords() throws IOException {
        System.out.println("═══ KEYWORD CONFIGURATION ═══");
        System.out.print("Enter first keyword: ");
        String keyword1 = reader.readLine().trim();
        
        // Validate keyword is not empty
        while (keyword1.isEmpty()) {
            System.out.print("Keyword cannot be empty. Enter first keyword: ");
            keyword1 = reader.readLine().trim();
        }
        
        System.out.print("Enter second keyword (press ENTER to use same as first): ");
        String keyword2 = reader.readLine().trim();
        
        // Use first keyword if second is empty
        if (keyword2.isEmpty()) {
            keyword2 = keyword1;
            System.out.println("→ Using '" + keyword1 + "' for both cipher matrices");
        }
        
        return new String[]{keyword1, keyword2};
    }
    
    /**
     * Prompts user to select encryption or decryption mode.
     * 
     * @return true for encryption, false for decryption
     * @throws IOException if input reading fails
     */
    public boolean getOperationMode() throws IOException {
        System.out.println("\n═══ OPERATION MODE ═══");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Select mode (1 or 2): ");
        
        String choice = reader.readLine().trim();
        
        // Validate input
        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.print("Invalid choice. Enter 1 or 2: ");
            choice = reader.readLine().trim();
        }
        
        boolean isEncrypt = choice.equals("1");
        System.out.println("→ Mode: " + (isEncrypt ? "ENCRYPT" : "DECRYPT"));
        
        return isEncrypt;
    }
    
    /**
     * Prompts user for input source (file path or URL).
     * 
     * @return String containing file path or URL
     * @throws IOException if input reading fails
     */
    public String getInputSource() throws IOException {
        System.out.println("\n═══ INPUT SOURCE ═══");
        System.out.print("Enter file path or URL: ");
        String source = reader.readLine().trim();
        
        // Validate source is not empty
        while (source.isEmpty()) {
            System.out.print("Source cannot be empty. Enter file path or URL: ");
            source = reader.readLine().trim();
        }
        
        return source;
    }
    
    /**
     * Prompts user for output filename.
     * Provides default filename if user doesn't specify one.
     * 
     * @return String containing output filename
     * @throws IOException if input reading fails
     */
    public String getOutputFileName() throws IOException {
        System.out.print("Enter output file name (default: cipher_output.txt): ");
        String filename = reader.readLine().trim();
        
        // Use default if empty
        if (filename.isEmpty()) {
            filename = "cipher_output.txt";
        }
        return filename;
    }
    
    /**
     * Displays success message after processing completes.
     * 
     * @param outputFile Name of the output file created
     */
    public void displaySuccess(String outputFile) {
        System.out.println("\n✓ Operation completed successfully!");
        System.out.println("Output written to: " + outputFile);
    }
    
    /**
     * Displays error message to user.
     * 
     * @param message Error message to display
     */
    public void displayError(String message) {
        System.err.println("\n✗ Error: " + message);
    }
}