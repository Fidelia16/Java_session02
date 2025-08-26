import java.util.Scanner;

public class session02_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so tu 1->7");
        int day = Integer.parseInt(scanner.nextLine());
        switch (day) {
            case 1:
                System.out.println("chu nhat");
                break;
            case 2:
                System.out.println("thu 2");
                break;
            case 3:
                System.out.println("thu 3");
                break;
            case 4:
                System.out.println("thu 4");
                break;
            case 5:
                System.out.println("thu 5");
                break;
            case 6:
                System.out.println("thu 6");
                break;
            case 7:
                System.out.println("thu 7");
                break;
            default:
                System.out.println("So nhap vao khong hop le");
        }
    }
}
