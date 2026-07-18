// Parent Class
class Document {
    public void openDocument() {
        System.out.println("Opening a generic document...");
    }
}

// Child Class 1
class PDFDocument extends Document {
    @Override
    public void openDocument() {
        System.out.println("Opening PDF Document in Adobe Reader.");
    }
}

// Child Class 2
class WordDocument extends Document {
    @Override
    public void openDocument() {
        System.out.println("Opening Word Document in Microsoft Word.");
    }
}

// Main Execution
public class polymorphism1 {
    public static void main(String[] args) {
        // Polymorphism: Declaring them as 'Document', but creating specific child objects
        Document doc1 = new PDFDocument();
        Document doc2 = new WordDocument();

        // Java figures out the exact object type at runtime and runs the correct method
        doc1.openDocument(); // Outputs: Opening PDF Document in Adobe Reader.
        doc2.openDocument(); // Outputs: Opening Word Document in Microsoft Word.
    }
}
