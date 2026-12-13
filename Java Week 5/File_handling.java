import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class FileHandling{

    public static void main(String[] args) {

        String filePath = "C:\\Users\\gnane\\OneDrive\\Desktop\\Internnova 2\\Java Week 5\\students.txt";

        try {
            File file = new File(filePath);

            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }

            FileOutputStream fos = new FileOutputStream(file);

            String studentInfo =
                    "Student ID: 101\n" +
                    "Student Name: Gnaneswar\n" +
                    "Course: Java Programming\n" +
                    "Marks: 90\n";

            fos.write(studentInfo.getBytes());

            fos.close();

            System.out.println("Student information written successfully.");

            FileInputStream fis = new FileInputStream(file);

            int data;

            System.out.println("\n----- Student Information -----");

            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }

            fis.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
