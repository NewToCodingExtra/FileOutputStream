import java.io.*;
import javax.swing.*;

public class BookDetails extends Book implements Savable{
    private String description;
    private File file;
    
    public BookDetails(String t, String a, String[] g, int pn, double p, String d, File f) {
        super(t, a, g, pn, p);
        file = f;
        description = d;
    }
    public void setDescription(String d) {
        description = d;
    }
    @Override
    public void save() {
        File pFile = file.getParentFile();
        try {
            if(!pFile.exists()) {
                pFile.mkdirs();
            }
            if(!file.exists()) {
                file.createNewFile();
            }
            writeToFile();
         
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "[ERROR] "+ e.getMessage(),"ERROR", JOptionPane.ERROR_MESSAGE);
        } 
    }
    public void writeToFile() throws IOException {
        FileOutputStream fos = new FileOutputStream(file, true);
        String title = getTitle();
        String author = getAuthor();
        String[] genres = getGenres();
        int pageNum = getPageNum();
        double price = getPrice();
        String fGenres = "";
        for (int i = 0; i < genres.length; i++) {
            fGenres += genres[i];
            if (i < genres.length - 1) {
                fGenres += ", ";
            }
        }
        String bookDetails = String.format("[%s|%s|%s|%d|%.2f|%s]\n", title, author, fGenres, pageNum, price, description);

        fos.write(bookDetails.getBytes());
    }
    @Override
    public String getDescription() {
        return description;
    }
}
