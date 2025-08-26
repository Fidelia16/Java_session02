import java.util.Scanner;

public class session02_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age;
        while (true) {
            System.out.println("Nhap so tuoi cua ban");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                if (age <= 0) {
                    System.out.println("Vui long nhap so nguyen va lon hon 0");
                } else {
                    System.out.printf("So tuoi cua ban la %d", age);
                    break;
                }
            }else {
                System.out.println("Vui long nhap so nguyen va lon hon 0");
                scanner.next();
            }
        }
    }}
