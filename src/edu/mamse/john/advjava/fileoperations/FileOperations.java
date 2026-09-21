package edu.mamse.john.advjava.fileoperations;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileOperations {
	public static void example() {
		String fileName = "student.txt";

        try {
            // 1. Create a file
            File file = new File(fileName);

            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }

            // 2. Write data to the file
            FileWriter writer = new FileWriter(fileName);
            writer.write("Name: John\n");
            writer.write("Course: B.Sc Computer Science\n");
            writer.write("College: ABC College\n");
            writer.close();

            System.out.println("Data written successfully.");

            // 3. Read data from the file
            FileReader reader = new FileReader(fileName);
            int ch;

            System.out.println("\nFile Contents:");
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
            reader.close();

            // 4. Append data to the file
            FileWriter appendWriter = new FileWriter(fileName, true);
            appendWriter.write("Marks: 85\n");
            appendWriter.close();

            System.out.println("\nData appended successfully.");

            // 5. Read the updated file
            BufferedReader br = new BufferedReader(new FileReader(fileName));

            System.out.println("\nUpdated File Contents:");
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

            // 6. Delete the file
            if (file.delete()) {
                System.out.println("\nFile deleted successfully.");
            } else {
                System.out.println("\nUnable to delete the file.");
            }

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
	}
}
