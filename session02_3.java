import java.util.Scanner;
public class session02_3 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Nhap 1 so nguyen duong");
        int num= Integer.parseInt(scanner.nextLine());
        int sum=0;
        if(num<=0){
            System.out.println("So nhap vao khong hop le");
        }else {
            for (int i=0;i<=num;i++){
                sum+=i;
            }
        }
        System.out.printf("Tong tu 0 den %d la %d",num, sum);
    }
}
