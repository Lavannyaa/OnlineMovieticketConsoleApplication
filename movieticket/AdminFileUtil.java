package movieticket;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class AdminFileUtil {

    private static final String FILE_NAME = "admins.txt";

    public static void saveAdmin(Admin admin) {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter fw = new FileWriter(file, true);

            // ✅ FIXED: using correct getters
            fw.write(
                admin.getUserId() + "," +
                admin.getUsername() + "," +
                admin.getPassword() + "," +
                admin.getEmail() + "," +              // added email
                admin.getAdminLevel()                 // this was causing error
            );

            fw.write(System.lineSeparator());
            fw.close();

            System.out.println("Admin saved successfully!");

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}

