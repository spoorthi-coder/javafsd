// Parent Class
class Document {

    // Method to be overridden
    public void print() {
        System.out.println("Printing a generic document...");
    }
}

// Child Class 1
class PDFDocument extends Document {

    @Override
    public void print() {
        System.out.println("Printing PDF Document...");
    }
}

// Child Class 2
class WordDocument extends Document {

    @Override
    public void print() {
        System.out.println("Printing Word Document...");
    }
}

// Child Class 3
class ExcelDocument extends Document {

    @Override
    public void print() {
        System.out.println("Printing Excel Spreadsheet...");
    }
}

// Main Class
public class PrintingSystem {

    public static void main(String[] args) {

        // Polymorphic Array
        Document[] documents = {
            new PDFDocument(),
            new WordDocument(),
            new ExcelDocument()
        };

        System.out.println("Printing All Documents:\n");

        // Runtime Polymorphism
        for (Document doc : documents) {
            doc.print();
        }
    }
}