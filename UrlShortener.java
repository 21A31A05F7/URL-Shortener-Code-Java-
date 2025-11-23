import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class UrlShortener {

    // HashMap to store shortCode → originalURL
    private static HashMap<String, String> urlMap = new HashMap<>();
    private static final String BASE_URL = "http://short.ly/";
    private static final String CHAR_SET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static Random random = new Random();

    // Method to generate random 6-character short code
    private static String generateShortCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(CHAR_SET.length());
            code.append(CHAR_SET.charAt(index));
        }
        return code.toString();
    }

    // Method to shorten URL
    public static String shortenURL(String longUrl) {
        String shortCode = generateShortCode();
        urlMap.put(shortCode, longUrl);
        return BASE_URL + shortCode;
    }

    // Method to retrieve original URL
    public static String getOriginalURL(String shortUrl) {
        String code = shortUrl.replace(BASE_URL, "");
        return urlMap.getOrDefault(code, "URL not found!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- URL SHORTENER APPLICATION ---");
            System.out.println("1. Shorten URL");
            System.out.println("2. Retrieve Original URL");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter long URL: ");
                    String longUrl = sc.nextLine();
                    String shortUrl = shortenURL(longUrl);
                    System.out.println("Shortened URL: " + shortUrl);
                    break;

                case 2:
                    System.out.print("Enter shortened URL: ");
                    String shortInput = sc.nextLine();
                    System.out.println("Original URL: " + getOriginalURL(shortInput));
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
