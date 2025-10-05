import java.io.*;


public class main10 {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("source.bin");
             FileOutputStream fos = new FileOutputStream("copy.bin")) {

            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
            System.out.println("File copied successfully!");
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
    
}
