import java.util.Scanner; 

public class MainAritmatika { 
     public static void main(String[] args) { 
        Scanner in = new Scanner(System.in); 
        System.out.print("masukkan nilai 1 : "); 
        int nil1 = in.nextInt(); 
        System.out.print("masukkan nilai 2 : "); 
        int nil2 = in.nextInt(); 
 //memanggil method static 
        Aritmatika.hitungPengurangan(nil1, nil2); 
        System.out.print("masukkan nilai 1 : "); 
        nil1 = in.nextInt(); 
        System.out.print("masukkan nilai 2 : "); 
        nil2 = in.nextInt(); 
 //memanggil method static 
        Aritmatika.hitungPerkalian(nil1, nil2); 
        System.out.print("masukkan nilai 1 : "); 
        nil1 = in.nextInt(); 
        System.out.print("masukkan nilai 2 : "); 
        nil2 = in.nextInt(); 
//memanggil method static 
        Aritmatika.hitungPenjumlahan(nil1, nil2); 
        Aritmatika arit = new Aritmatika();

        double hasil = arit.hitungPembagian(String.valueOf(nil1), String.valueOf(nil2));
        
        System.out.println("=================================");
        System.out.println("======Fardhan Haikal Taufik======");
        System.out.println("=======255150707111008TI-A=======");
        System.out.println("Total operasi: " + Aritmatika.jumlahOperasi);
        System.out.println("nilai pembagian adalah : " + hasil);

        in.close();
    } 
}
