package taskclass;

import java.io.File;
import java.util.Scanner;

public interface UserReader {
    User[] readUser();

    int getUserCount(File file);

    void retrieveUserInFile(File file, User[] users);
}

class CSVUserReader implements UserReader {
    private String path;

    public CSVUserReader(String path) {
        this.path = path;
    }

    @Override
    public User[] readUser() {
        File file = new File(path);
        int userSum = getUserCount(file);
        User[] users = new User[userSum];
        retrieveUserInFile(file, users);
        return users;
    }

    @Override
    public int getUserCount(File file) {
        int userSum = 0;
        try (Scanner scanner1 = new Scanner(file)) {
            scanner1.nextLine();
            while (scanner1.hasNextLine()) {
                scanner1.nextLine();
                userSum++;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return userSum;
    }

    @Override
    public void retrieveUserInFile(File file, User[] users) {
        int userIndex = 0;
        try (Scanner scanner1 = new Scanner(file)) {
            scanner1.nextLine();
            while (scanner1.hasNextLine()) {
                String line = scanner1.nextLine();
                String[] parts = line.split("\\|");
                User user = new User();
                user.setId(Integer.parseInt(parts[0]));
                user.setName(parts[1]);
                user.setWaterCountDay(Integer.parseInt(parts[2]));
                user.setWaterCountNight(Integer.parseInt(parts[3]));
                user.setGasCount(Integer.parseInt(parts[4]));
                user.setElectroCountDay(Integer.parseInt(parts[5]));
                user.setElectroCountNight(Integer.parseInt(parts[6]));
                users[userIndex++] = user;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

