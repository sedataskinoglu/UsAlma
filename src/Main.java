import java.util.Scanner;
public class Main {
    static int usAlma(int a, int b){
        int result=1;
        for(int i=1 ; i<=b ; i++){
            result*=a;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.print("Taban degerini giriniz:");
            int a = sc.nextInt();

            System.out.print("Us degerini giriniz:");
            int b = sc.nextInt();

            System.out.println("Sonuc="+ usAlma(a,b));

        }

    }
}