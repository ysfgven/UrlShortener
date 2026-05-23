import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DatabaseManager.getConnection()) {
            System.out.println(">> Database connection successfully established!");

            UrlDao dao = new UrlDao(conn);
            UrlShortener shortener = new UrlShortener();
            Scanner scanner = new Scanner(System.in);

            while(true){
                System.out.println("\n--- URL SHORTENER SYSTEM ---");
                System.out.println("1.Shorten Long URL");
                System.out.println("2.Resolve Short Code");
                System.out.println("3.Exit");
                System.out.print("Your choice: ");
                String line = scanner.nextLine().trim();
                int choice;

                try{
                    choice = Integer.parseInt(line);
                }catch (NumberFormatException e) {
                    System.out.println(">> Invalid choice, please enter 1, 2 or 3.");
                    continue;
                }
                if (choice == 1){
                    System.out.print("Enter the long URL to shorten: ");
                    String originalUrl = scanner.nextLine();
                    long dbId = dao.saveUrl(originalUrl);
                    if (dbId != -1) {
                        String shortCode = shortener.encodeBase62(dbId);
                        System.out.println(">> URL successfully shortened!");
                        System.out.println(">> Short Code : " + shortCode);
                        System.out.println(">> Short Link : yusuf.link/" + shortCode);
                    } else {
                        System.out.println(">> Error: Failed to save URL to database.");
                    }
                } else if (choice == 2) {
                    System.out.print("Enter short code or full link (e.g. yusuf.link/abc): ");
                    String input = scanner.nextLine().trim();

                    String shortCode = input.contains("/") ? input.substring(input.lastIndexOf("/") + 1):input;

                    if(shortCode.isEmpty()){
                        System.out.println(">> Error: Invalid input, short code cannot be empty.");
                        continue;
                    }
                    long dbId = shortener.decodeBase62(shortCode);
                    String originalUrl = dao.getLongUrl(dbId);
                    if(originalUrl != null){
                        System.out.println(">> Original URL Found: " + originalUrl);
                    }else{
                        System.out.println(">> Error: No URL found for the given short code!");
                    }
                }else if(choice == 3){
                    System.out.println("Exiting system... Goodbye!");
                    DatabaseManager.shutdown();
                    break;
                }else {
                    System.out.println(">> Invalid choice, please enter 1, 2 or 3.");
                }
            }
        }catch(SQLException e) {
            System.out.println(">> ERROR: Database connection failed!");
            e.printStackTrace();
        }
    }
}