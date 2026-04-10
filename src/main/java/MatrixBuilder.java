/**
 * Constructs the four 5x5 matrices required for Four-Square Cipher.
 * 
 * The Four-Square Cipher uses four matrices:
 * - Top-Left (TL): Standard alphabet matrix (plaintext)
 * - Top-Right (TR): Keyword-based matrix (ciphertext)
 * - Bottom-Left (BL): Keyword-based matrix (ciphertext)
 * - Bottom-Right (BR): Standard alphabet matrix (plaintext)
 * 
 * Matrix construction process:
 * 1. Clean keyword (uppercase, J->I, remove non-alpha)
 * 2. Remove duplicate letters from keyword
 * 3. Fill remaining cells with alphabet letters not yet used
 * 
 */

public class MatrixBuilder {
    
    // Standard 25-letter alphabet (J merged into I)
    private static final String ALPHABET = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
    
    /**
     * Builds all four matrices for the Four-Square Cipher.
     * 
     * @param keyword1 First keyword for TR (Top-Right) matrix
     * @param keyword2 Second keyword for BL (Bottom-Left) matrix
     * @return 3D array [4][5][5] containing all four matrices in order: TL, TR, BL, BR
     */
    public char[][][] buildMatrices(String keyword1, String keyword2) {
        // Create 3D array: 4 matrices, each 5x5
        char[][][] matrices = new char[4][5][5];
        
        // Build the four matrices
        matrices[0] = buildStandardMatrix(); // TL: Standard plaintext
        matrices[1] = buildKeywordMatrix(keyword1); // TR: Keyword 1 ciphertext
        matrices[2] = buildKeywordMatrix(keyword2); // BL: Keyword 2 ciphertext
        matrices[3] = buildStandardMatrix(); // BR: Standard plaintext
        
        return matrices;
    }
    
    /**
     * Builds a standard 5x5 matrix with alphabet in sequential order.
     * Layout: ABCDE / FGHIK / LMNOP / QRSTU / VWXYZ
     * 
     * @return 2D char array [5][5] containing standard alphabet
     */
    private char[][] buildStandardMatrix() {
        char[][] matrix = new char[5][5];
        int index = 0;
        
        // Fill matrix row by row
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                matrix[row][col] = ALPHABET.charAt(index);
                index++;
            }
        }
        
        return matrix;
    }
    
    /**
     * Builds a 5x5 matrix based on a keyword.
     * Process:
     * 1. Clean keyword and remove duplicates
     * 2. Add unique keyword letters first
     * 3. Fill remaining cells with unused alphabet letters
     * 
     * Uses native arrays only - NO ArrayList or HashSet.
     * 
     * @param keyword The keyword to base the matrix on
     * @return 2D char array [5][5] containing keyword-based matrix
     */
    private char[][] buildKeywordMatrix(String keyword) {
        char[][] matrix = new char[5][5];
        
        // Clean the keyword (uppercase, J->I, alpha only)
        String cleanKeyword = cleanText(keyword);
        
        // Track which characters have been used (26 letters A-Z)
        // Index 0 = 'A', Index 1 = 'B', etc.
        boolean[] used = new boolean[26];
        
        // Build sequence of 25 unique characters for the matrix
        char[] sequence = new char[25];
        int seqIndex = 0;
        
        // PHASE 1: Add unique characters from keyword
        for (int i = 0; i < cleanKeyword.length() && seqIndex < 25; i++) {
            char ch = cleanKeyword.charAt(i);
            int alphaIndex = ch - 'A'; // Convert to 0-25 index
            
            // Only add if not already used
            if (!used[alphaIndex]) {
                sequence[seqIndex] = ch;
                seqIndex++;
                used[alphaIndex] = true;
            }
        }
        
        // PHASE 2: Fill remaining positions with unused alphabet letters
        for (int i = 0; i < ALPHABET.length() && seqIndex < 25; i++) {
            char ch = ALPHABET.charAt(i);
            int alphaIndex = ch - 'A';
            
            // Only add if not already used
            if (!used[alphaIndex]) {
                sequence[seqIndex] = ch;
                seqIndex++;
                used[alphaIndex] = true;
            }
        }
        
        // PHASE 3: Populate the 5x5 matrix from the sequence
        int index = 0;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                matrix[row][col] = sequence[index];
                index++;
            }
        }
        
        return matrix;
    }
    
    /**
     * Cleans text for cipher processing.
     * Rules:
     * - Convert to uppercase
     * - Replace 'J' with 'I' (25-letter alphabet)
     * - Remove all non-alphabetic characters
     * 
     * Uses StringBuilder for efficient string building.
     * 
     * @param text Raw input text
     * @return Cleaned text containing only uppercase A-Z (no J)
     */
    private String cleanText(String text) {
        StringBuilder cleaned = new StringBuilder();
        
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toUpperCase(text.charAt(i));
            
            // Replace J with I
            if (ch == 'J') {
                ch = 'I';
            }
            
            // Only keep alphabetic characters
            if (ch >= 'A' && ch <= 'Z') {
                cleaned.append(ch);
            }
        }
        
        return cleaned.toString();
    }
}