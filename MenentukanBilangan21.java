import java.util.Scanner;
    public class MenentukanBilangan21 {
    
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);

// Deklarasi Variabel
            int a= 20;
            int b= 30;
            int c= 50;
//Menentukan Bilangan Terkecil
            if (a == b && b == c) {
                System.out.println("Ketiga bilangan sama besar: " + a);
                
            } else if (a == b && a < c) {
                System.out.println("Ada beberapa angka terkecil: \" + a + \" (Angka Pertama dan Kedua)");

            } else if ( b == c && b < a) {
                System.out.println("Ada beberapa angka terkecil: \" + b + \" (Angka Kedua dan Ketiga)\")");

            } else if ( a < b && a < c) {
                System.out.println(" Angka terkecil adalah " + a);

            } else if ( b < c) {
                System.out.println("Angka terkecil adalah " + b);

            } else{
                System.out.println("Angka terkecil adalah " + c);
            }
        
        }
    }