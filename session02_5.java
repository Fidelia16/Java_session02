import java.util.Scanner;
public class session02_5 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Nhap so tu 1->12");
        int month= Integer.parseInt(scanner.nextLine());
        if (month>12||month<1){
            System.out.println("Thang khong hop le");
        }
        switch (month){
            case 1,3,5,7,8,10,12:
                System.out.println("Thang co 31 ngay");
                break;
            case 4,6,9,11:
                System.out.println("Thang co 30 ngay");
                break;
            case 2:
                System.out.println("Thang co 28 hoac 29 ngay");
        }
    }
}
