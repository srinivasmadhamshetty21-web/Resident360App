package utils;

/**
 * TestDataHelper - Generates dynamic test data
 * Use for data that must be unique every test run
 */
public class TestDataHelper {

	// Generates random valid 10 digit Indian mobile number
    public static String generateRandomMobileNumber() {
        int[] validPrefixes = {6, 7, 8, 9};
        int prefix = validPrefixes[(int) (Math.random() * 4)];
        long remaining = (long) (Math.random() * 1000000000L);
        return prefix + String.format("%09d", remaining);
    }

    // Generates random name - unique every run
    public static String generateRandomName() {
        String[] firstNames = {"Amit", "Rahul", "Priya", "Sneha", "Raj",
                               "Neha", "Vikram", "Pooja", "Arjun", "Anita"};
        long timestamp = System.currentTimeMillis();
        String randomFirst = firstNames[(int)(Math.random() * firstNames.length)];
        return randomFirst + timestamp;
    }

    // Generates random email - unique every run using timestamp
    public static String generateRandomEmail() {
        long timestamp = System.currentTimeMillis();
        return "testuser" + timestamp + "@gmail.com";
    }
}