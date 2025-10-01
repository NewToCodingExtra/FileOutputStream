import java.io.*;
import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        String path = "C:/Users/Joshua/OneDrive/Documents/NewFileHere/Book_Records.txt";
        File file = new File(path);

        Book[] books = {
            new BookDetails("Code in C", "John Chris", new String[]{"Tutorial", "Programming", "Advance"}, 600, 1200.0, "Easy to follow programming for C", file),
            new BookDetails("Code in Java", "John Doe", new String[]{"Tutorial", "OOP", "Advanced"}, 500, 1500.0, "Easy to follow programming for Java", file),
            new BookDetails("History of Philippines", "Maria Santos", new String[]{"History", "Culture"}, 300, 800.0, "Comprehensive coverage of Philippine history and culture.", file),
            new BookDetails("Healthy Cooking", "Anna Cruz", new String[]{"Cooking", "Lifestyle", "Health"}, 250, 950.0, "Nutritious and delicious recipes for daily meals.", file),
            new BookDetails("The Solar System", "James Clark", new String[]{"Science", "Astronomy"}, 400, 1100.0, "A beginner-friendly guide to planets and space exploration.", file),
            new BookDetails("Mastering Photography", "Carlos Rivera", new String[]{"Art", "Photography"}, 280, 1000.0, "Step-by-step guide to creative and professional photography.", file),
            new BookDetails("Financial Freedom", "Sophia Tan", new String[]{"Finance", "Self-Help"}, 350, 1200.0, "Learn how to save, invest, and grow your wealth wisely.", file),
            new BookDetails("The Mystery Mansion", "Liam Cruz", new String[]{"Fiction", "Mystery", "Thriller"}, 420, 890.0, "A thrilling story full of suspense and secrets.", file),
            new BookDetails("Gardening Made Easy", "Ella Flores", new String[]{"Gardening", "Lifestyle"}, 200, 750.0, "Practical tips to grow your own fruits and vegetables.", file),
            new BookDetails("Introduction to Psychology", "Dr. Andrew Smith", new String[]{"Education", "Psychology"}, 600, 1450.0, "Comprehensive guide to human behavior and the mind.", file),
            new BookDetails("World Atlas", "Global Press", new String[]{"Geography", "Reference"}, 700, 2000.0, "A detailed atlas with maps and facts from around the world.", file),
            new BookDetails("Beginner’s Guitar", "Mark Lee", new String[]{"Music", "Learning"}, 180, 650.0, "Simple lessons for anyone wanting to learn guitar.", file)
        };

        for(Book b : books) {
            if(b instanceof BookDetails)
                ((BookDetails) b).save();
        }
        JOptionPane.showMessageDialog(null, "Run is successful", "Finished Excecuting", JOptionPane.INFORMATION_MESSAGE);

    }
}
