package taskclass;

import java.io.IOException;
import java.util.Scanner;

public class MainForUsers {
    public static void main(String[] args) throws IOException {
        try (Scanner scanner = new Scanner(System.in)) {
            String path = scanner.nextLine();
            int maxIntake = scanner.nextInt();
            UserReader reader = new CSVUserReader(path);
            UserFilter filter = new EcoUserFilter(maxIntake);
            UserWriter writer = new CSVUserWriter(path);
            User[] inputData = reader.readUser();
            User[] ecoUser = filter.filterUser(inputData);
            writer.writerUser(ecoUser);
        }
    }
}
