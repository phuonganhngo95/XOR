package XOR;// XORCipher.java
import java.util.Scanner;

public class XOR {
    public static String xorEncryptDecrypt(String plaintextBinary, String keystreamBinary) {
        if (plaintextBinary.length() != keystreamBinary.length()) {
            throw new IllegalArgumentException("Độ dài plaintext và keystream phải bằng nhau");
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < plaintextBinary.length(); i++) {
            int pBit = Character.getNumericValue(plaintextBinary.charAt(i));
            int kBit = Character.getNumericValue(keystreamBinary.charAt(i));
            result.append(pBit ^ kBit);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== XOR.XOR OPERATION EXAMPLE ===");

        // Nhập bản rõ nhị phân
        System.out.print("Nhập bản rõ (dạng bit): ");
        String plaintext = scanner.nextLine();

        // Nhập khóa nhị phân
        System.out.print("Nhập khóa (dạng bit): ");
        String keystream = scanner.nextLine();

        // Kiểm tra độ dài
        if (plaintext.length() != keystream.length()) {
            System.out.println("Lỗi: Độ dài plaintext và keystream phải bằng nhau!");
            return;
        }

        System.out.println("\nKết quả:");
        System.out.println("Bản rõ P:  " + plaintext);
        System.out.println("Khóa Z:    " + keystream);

        // Mã hóa
        String ciphertext = xorEncryptDecrypt(plaintext, keystream);
        System.out.println("Bản mã C:  " + ciphertext);

        // Giải mã
        String decrypted = xorEncryptDecrypt(ciphertext, keystream);
        System.out.println("Giải mã:   " + decrypted);
    }
}
