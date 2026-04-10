/**
 * Implements the core Four-Square Cipher encryption and decryption algorithms.
 * ENCRYPTION:
 * 1. Clean text (uppercase, J->I, alpha only)
 * 2. Split into bigrams (pairs of characters)
 * 3. For each bigram (A, B):
 *    - Find A's position (row, col) in TL matrix
 *    - Find B's position (row, col) in BR matrix
 *    - Encrypted char 1: TR[row_of_A][col_of_B]
 *    - Encrypted char 2: BL[row_of_B][col_of_A]
 * 
 * DECRYPTION:
 * 1. Clean text
 * 2. Split into bigrams
 * 3. For each bigram (C, D):
 *    - Find C's position in TR matrix
 *    - Find D's position in BL matrix
 *    - Decrypted char 1: TL[row_of_C][col_of_D]
 *    - Decrypted char 2: BR[row_of_D][col_of_C]
 */

public class CipherEngine {
    
    // The four 5x5 matrices: [0]=TL, [1]=TR, [2]=BL, [3]=BR
    private char[][][] matrices;
    
    /**
     * Constructor initializes the cipher engine with pre-built matrices.
     * 
     * @param matrices 3D array [4][5][5] containing TL, TR, BL, BR matrices
     */
    public CipherEngine(char[][][] matrices) {
        this.matrices = matrices;
    }
    
    /**
     * Encrypts plaintext using Four-Square Cipher algorithm.
     * 
     * Process:
     * 1. Clean and prepare text
     * 2. Create bigrams
     * 3. For each bigram, lookup positions and encrypt
     * 
     * @param plaintext The text to encrypt
     * @return Encrypted cipher text
     */
    public String encrypt(String plaintext) {
        // Cleans the text
        String cleaned = cleanText(plaintext);
        
        // Splits into bigrams
        String[] bigrams = createBigrams(cleaned);
        
        // Encrypts each bigram
        StringBuilder ciphertext = new StringBuilder();
        
        for (int i = 0; i < bigrams.length; i++) {
            String bigram = bigrams[i];
            char first = bigram.charAt(0);
            char second = bigram.charAt(1);
            
            // Find positions in plaintext matrices (TL and BR)
            int[] posFirst = findPosition(matrices[0], first);   // Position in TL
            int[] posSecond = findPosition(matrices[3], second); // Position in BR
            
            // Encrypt using ciphertext matrices (TR and BL)
            // First encrypted char: TR matrix at [row of first][col of second]
            char encFirst = matrices[1][posFirst[0]][posSecond[1]];
            
            // Second encrypted char: BL matrix at [row of second][col of first]
            char encSecond = matrices[2][posSecond[0]][posFirst[1]];
            
            // Append encrypted bigram to result
            ciphertext.append(encFirst);
            ciphertext.append(encSecond);
        }
        
        return ciphertext.toString();
    }
    
    /**
     * Decrypts ciphertext using Four-Square Cipher algorithm.
     * 
     * Process:
     * 1. Cleans and prepares text
     * 2. Creates bigrams
     * 3. For each bigram, lookup positions and performs decryption
     * 
     * @param ciphertext The text to decrypt
     * @return Decrypted plaintext
     */
    public String decrypt(String ciphertext) {
        // Step 1: Clean the text
        String cleaned = cleanText(ciphertext);
        
        // Step 2: Split into bigrams
        String[] bigrams = createBigrams(cleaned);
        
        // Step 3: Decrypt each bigram
        StringBuilder plaintext = new StringBuilder();
        
        for (int i = 0; i < bigrams.length; i++) {
            String bigram = bigrams[i];
            char first = bigram.charAt(0);
            char second = bigram.charAt(1);
            
            // Find positions in ciphertext matrices (TR and BL)
            int[] posFirst = findPosition(matrices[1], first);   // Position in TR
            int[] posSecond = findPosition(matrices[2], second); // Position in BL
            
            // Decrypt using plaintext matrices (TL and BR)
            // First decrypted char: TL matrix at [row from TR][col from BL]
            char decFirst = matrices[0][posFirst[0]][posSecond[1]];
            
            // Second decrypted char: BR matrix at [row from BL][col from TR]
            char decSecond = matrices[3][posSecond[0]][posFirst[1]];
            
            // Append decrypted bigram to result
            plaintext.append(decFirst);
            plaintext.append(decSecond);
        }
        
        return plaintext.toString();
    }
    
    /**
     * Cleans text for cipher processing.
     * 
     * @param text Raw input text
     * @return Cleaned text
     */
    private String cleanText(String text) {
        StringBuilder cleaned = new StringBuilder();
        
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toUpperCase(text.charAt(i));
            
            // Replace J with I (25-letter alphabet)
            if (ch == 'J') {
                ch = 'I';
            }
            
            // Keep only alphabetic characters
            if (ch >= 'A' && ch <= 'Z') {
                cleaned.append(ch);
            }
        }
        
        return cleaned.toString();
    }
    
    /**
     * Splits text into bigrams.
     * If text has odd length, appends 'X' as padding.
     * 
     * @param text Cleaned text to split
     * @return Array of bigram strings.
     */
    private String[] createBigrams(String text) {
        // Pad with 'X' if odd length
        if (text.length() % 2 != 0) {
            text += 'X';
        }
        
        // Calculate number of bigrams needed
        int bigramCount = text.length() / 2;
        
        // Create native array for bigrams
        String[] bigrams = new String[bigramCount];
        
        // Extract bigrams
        for (int i = 0; i < bigramCount; i++) {
            int startIndex = i * 2;
            bigrams[i] = text.substring(startIndex, startIndex + 2);
        }
        
        return bigrams;
    }
    
    /**
     * Finds the row and column position of a character in a matrix.
     * 
     * @param matrix The 5x5 matrix to search
     * @param target The character to find
     * @return int[2] where [0] = row, [1] = column
     */
    private int[] findPosition(char[][] matrix, char target) {
        // Search through all cells
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                if (matrix[row][col] == target) {
                    // if found it - return position as int array
                    return new int[]{row, col};
                }
            }
        }
        
        // Should never reach here with valid cipher input
        // Return top-left position as fallback
        return new int[]{0, 0};
    }
}