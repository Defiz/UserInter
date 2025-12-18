package taskclass;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public interface UserWriter {
    void writerUser(User[] users);
}

class CSVUserWriter implements UserWriter {
    private String path;

    CSVUserWriter(String path) {
        this.path = path;
    }

    @Override
    public void writerUser(User[] users) {
        File newFile = new File(path);
        try (PrintWriter pw = new PrintWriter("userEco.txt")) {
            for (User user : users) {
                if (user != null) {
                    pw.println(user.prettyPrint());
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}

