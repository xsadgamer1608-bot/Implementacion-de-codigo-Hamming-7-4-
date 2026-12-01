import java.util.*;

public class App {

    public static int[] encode(int d1, int d2, int d3, int d4) {
        int p1 = d1 ^ d2 ^ d4;
        int p2 = d1 ^ d3 ^ d4;
        int p3 = d2 ^ d3 ^ d4;

        return new int[]{p1, p2, d1, p3, d2, d3, d4};
    }

    public static int[] decode(int[] code) {
        int s1 = code[0] ^ code[2] ^ code[4] ^ code[6];
        int s2 = code[1] ^ code[2] ^ code[5] ^ code[6];
        int s3 = code[3] ^ code[4] ^ code[5] ^ code[6];

        int position = s1 + s2 * 2 + s3 * 4;
        if (position >= 1 && position <= 7) {
            code[position - 1] ^= 1;
        }

        return new int[]{code[2], code[4], code[5], code[6]};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Palabra de 4 bits: ");
        String data = scanner.nextLine().trim();

        if (!data.matches("[01]{4}")) {
            System.out.println("Debe ingresar exactamente 4 bits.");
            return;
        }

        int d1 = data.charAt(0) - '0';
        int d2 = data.charAt(1) - '0';
        int d3 = data.charAt(2) - '0';
        int d4 = data.charAt(3) - '0';

        int[] encoded = encode(d1, d2, d3, d4);

        System.out.print("Código Hamming (7,4): ");
        System.out.println(Arrays.toString(encoded));

        System.out.print("Posición a alterar (0 para ninguna): ");
        int position = scanner.nextInt();

        if (position >= 1 && position <= 7) {
            encoded[position - 1] ^= 1;
        }

        int[] decoded = decode(encoded);

        System.out.print("Datos corregidos: ");
        System.out.println(Arrays.toString(decoded));
    }
}
