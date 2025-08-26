import java.util.Scanner;
public class session02_6 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Nhap 1 so nguyen");
        int num= Integer.parseInt(scanner.nextLine());
        if (num<0){
            num= -num;
        }
        int temp= num;
        int sum=0;
        while(temp!=0){
            sum+= temp%10;
            temp/=10;
        }
        System.out.println("Tong cac chu so "+num+" la: "+sum);
    }
}
