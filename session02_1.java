import java.util.Scanner;

public class session02_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap 1 so nguyen");
        int inter = Integer.parseInt(scanner.nextLine());
        if (inter == 0) {
            System.out.printf("So %d khong phai chan cung khong phai le%n", inter);
        } else if (inter % 2 == 0) {
            System.out.printf("so %d la so nguyen%n", inter);
        } else{
            System.out.printf("so %d khong phai la so nguyen%n", inter);
        }
    }
}