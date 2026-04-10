/**
 * Main Application Entry Point
 * 
 * It coordinates between the user interface, cipher engine, and file processing components.
 */

public class FourSquareCipher {
    
    public static void main(String[] args) {
        try {
            // Create CLI interface
            UserInterface ui = new UserInterface();
            
            // Display welcome and get user inputs
            ui.displayBanner();
            String[] keywords = ui.getKeywords();
            boolean encryptMode = ui.getOperationMode();
            String source = ui.getInputSource();
            String outputFile = ui.getOutputFileName();
            
            // Build cipher matrices
            MatrixBuilder matrixBuilder = new MatrixBuilder();
            char[][][] matrices = matrixBuilder.buildMatrices(keywords[0], keywords[1]);
            
            // Create cipher engine
            CipherEngine engine = new CipherEngine(matrices);
            
            // Process the input
            FileProcessor processor = new FileProcessor();
            processor.processInput(source, outputFile, engine, encryptMode);
            
            // Display success message
            ui.displaySuccess(outputFile);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}