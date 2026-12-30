/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package homework_w2;

/**
 *
 * @author Admin
 */
public class HOMEWORK_W2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Bài 1. Nhập vào số kWh điện tiêu thụ trong tháng của một hộ gia đình. Tính tổng số tiền điện phải trả theo biểu giá bậc thang
            System.out.println("Yeu cau 1. Tinh tien dien:");
        int sokWh = 230;
        double total = 0;
        if (sokWh < 0){
            System.out.println("So dien khong hop le");
            return;
        } else if (sokWh >= 0 && sokWh <= 50){
            total = sokWh * 1.806;
        } else if (sokWh >= 51 && sokWh <= 100){
            total = 50 * 1.806 + (sokWh - 50) * 1.866;
        } else if (sokWh >= 101 && sokWh <= 200){
            total = 50 * 1.806 + 50 * 1.866 + (sokWh - 100) * 2.167;
        } else{
            total = 50 * 1.806 + 50 * 1.866 + 100 * 2.167 + (sokWh - 200) * 2.729;
        }
        System.out.printf("- Mot ho GD tieu thu %d kWh mot thang va phai tra %.3f VND %n", sokWh, total);
        
        //Bài 2.  Nhập chiều cao $h$ ($h > 0$). Sử dụng 2 vòng lặp for lồng nhau để in ra tam giác vuông sao
            System.out.println("Yeu cau 2. In tam giac vuong sao");
        int h = 9;
        if (h <= 0){
            System.out.println("Chieu cao error");
            return; 
        } else{
            System.out.printf("- Voi chieu cao h = %d thi tam giac duoc in\n", h);
            for (int i = 1; i <= h; i++){
                for (int j = 1; j <= i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        
        //Bài 3. Nhập một số nguyên dương $N$
            System.out.println("Yeu cau 3. Kiem tra & in so N");
        int N = 7;
        int usd = 0;
        if (N < 0){
            System.out.println("So khong hop le");
        } else if (N == 0 || N == 1){
            System.out.println("Khong phai la so nguyen to");
        } else{
            for (int i = 2; i*i <= N; i ++){
                if (N % i == 0){
                   usd = usd + 1;
                   break;
                }
            }
            if (usd == 0){
                System.out.printf("- %d la so nguyen to \n", N);
            } else{
                System.out.printf("- %d khong phai so nguyen to \n", N);
            }
            }
        System.out.printf("- Cac so nguyen to nho hon %d: \n",N);
        for (int so = 2; so <= N; so ++){
            int c = 0;
            for (int u = 2; u*u <= so; u ++){
                if (so % u == 0){
                    c = 1;
                    break;
                }
            }    
            if (c != 0){
                continue;
            }
            System.out.println(so);
        }
        
        //Bài 4. Nhập vào 2 số nguyên dương $a$ và $b$
                System.out.println("Yeu cau 4: Tim uoc chung lon nhat & boi chung nho nhat");
        int a = 27;
        int b = 309;
        int c = a;
        int d = b;        
        if (a <= 0 || b <= 0){
            System.out.println("Error roi!");
        } 
        while (b != 0){
            int sd = a%b;
            a = b;
            b = sd;
        }
        int ucln = a;
        int bcnn = (c * d)/ucln;
        System.out.printf("So nguyen duong %d va %d co \n", c, d);
        System.out.println("- Uoc chung lon nhat: " + ucln);
        System.out.println("- Boi chung nho nhat: " + bcnn);
        
        //Bài 5. Nhập vào một số nguyên dương $N$ (Ví dụ: $N = 12321$).
        System.out.println("Yeu cau 5: Tinh tong & tim so dao nguoc");
        int soN = 12321;
        if (soN < 0){
            System.out.println("Error roi!");
        }else{
            int e = soN;
            int Total = 0;
            int sdn = 0;
            while (soN > 0){
                int key = soN % 10;  
                Total = Total + key;
                soN = soN /10;
                sdn = sdn * 10 + key;
            }
            System.out.printf("- Tong cac chu so cua %d: %d \n",e, Total);
            System.out.printf("- So dao nguoc cua %d: %d \n",e, sdn);
        if (sdn == e){
            System.out.printf("- %d la so Palindrome", e);
        }else{
            System.out.printf("- %d ko phai so Palindrome", e);
        }
        }
        
        //Bài 6. Chương trình tự động sinh một số ngẫu nhiên từ 1 đến 100
        System.out.println("Yeu cau 6: Game doan so");
        int target = (int)(Math.random() * 100) + 1;
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int g;
        int solan = 0;
        do{
            System.out.print("Nhap so ban doan (1-100) -> ... ");
            g = sc.nextInt();     
            solan ++;
            if (g>target){
                System.out.println("So ban doan LON HON so bi mat!");
            }else if (g<target){
                System.out.println("So ban doan NHO HON so bi mat!");
            }else{
                System.out.printf("MISSION COMPLETE! sau %d lan doan \n", solan);
            }
        }while (g != target);
    }
}   
