import java.util.Scanner;

public class Scan {
    public static String getdata() {
        System.out.print("Введите запрос: ");
        Scanner sc = new Scanner(System.in);
        String data = sc.nextLine();

        return data;
    }
}
class ScanInt {
    public static int getdata() {
        System.out.print("Введите номер статьи: ");
        Scanner sc = new Scanner(System.in);
        int data = sc.nextInt();

        return data;
    }
}