
// import java.io.File; 
// public class DeleteFile {
//     public static void main(String[] args){
//         File Obj = new File("myfile.txt");
//         if (Obj.delete()) {
//             System.out.println("The deleted file is : " + Obj.getName());
//         }
//         else {
//             System.out.println(
//                 "Failed in deleting the file.");
//         }
//     }
// }


// PAPER QUESTION IMPORTANT $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopy {
    public static void main(String[] args) {
        // Example file paths (change these to your actual file paths)
        String sourcePath = "myfile.txt";
        String destinationPath = "destination.txt";

        File sourceFile = new File(sourcePath);
        if(!sourceFile.exists()|| !sourceFile.isFile() ){
        System.out.println("Source file does not exist or ia not a valid fiel:"+ sourcePath);
        return;
        }

        // Use try-with-resources to ensure streams are closed automatically
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(destinationPath)) {

            byte[] buffer = new byte[1024]; // Buffer for reading chunks
            int bytesRead;

            // Read from source and write to destination
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            System.out.println("File copied successfully from " + sourcePath + " to " + destinationPath);

        } catch (IOException e) {
            System.err.println("Error occurred while copying file: " + e.getMessage());
        }
    }
}
