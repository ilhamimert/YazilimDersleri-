import java.util.Scanner;

public class Soru47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matris = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                matris[i][j] = sc.nextInt();
            }
        }

        boolean bulundu = false;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                boolean eyer = true;
                for (int k = 0; k < 3; k++) {
                    if (matris[i][k] < matris[i][j]) {
                        eyer = false;
                    }
                    if (matris[k][j] > matris[i][j]) {
                        eyer = false;
                    }
                }

                if (eyer) {
                    System.out.println("Eyer noktasi: " + matris[i][j] + " (satir " + i + ", sutun " + j + ")");
                    bulundu = true;
                }
            }
        }

        if (!bulundu) {
            System.out.println("Eyer noktasi yoktur.");
        }
    }
}
