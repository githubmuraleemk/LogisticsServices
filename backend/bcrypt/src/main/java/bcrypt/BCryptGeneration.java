package bcrypt;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptGeneration {
	
	public static void main(String[] args) {
        // Initialize the encoder
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // The raw password to encode
        String rawPassword = "admin123";

        // Encode the password
        String encodedPassword = encoder.encode(rawPassword);

        // Print the results
        System.out.println("Raw Password: " + rawPassword);
        System.out.println("Encoded Password: " + encodedPassword);

        // Verification check (BCrypt creates a new salt every time, 
        // so you must use matches() to verify)
        boolean isMatch = encoder.matches(rawPassword, encodedPassword);
        System.out.println("Does it match? " + isMatch);
    }

}
