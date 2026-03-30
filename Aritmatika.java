public class Aritmatika {
    static int jumlahOperasi = 0;
    public static void hitungPenjumlahan(int a,int b){
        jumlahOperasi++;
        int nilai = a+b;
        System.out.println("nilai penjumlahan adalah :"+nilai);
        hitungPerkalian(a, b);
    }
    public static void hitungPerkalian(int a, int b){  
        jumlahOperasi++;
        int nilai = a*b; 
        System.out.println("nilai perkalian adalah : "+nilai);  
       // hitungPenjumlahan(a, b);
    } 
    public static void hitungPengurangan(int a, int b){ 
        jumlahOperasi++; 
        int nilai = a-b; 
        System.out.println("nilai pengurangan adalah : "+nilai);
    } 
    public double hitungPembagian(String nil, String nil2){
        jumlahOperasi++;
        double a = Double.parseDouble(nil);
        double b = Double.parseDouble(nil2);
        return a / b;
    }
}

