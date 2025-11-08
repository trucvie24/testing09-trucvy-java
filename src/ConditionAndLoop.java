import java.util.Scanner;

public class ConditionAndLoop {
    public static void main(String[] args) {
//        Bai q : nhap so nguyen tu ban phim.Kiem tra so do
//        la so chan hay le
//        input: Số nguyên nhập từ bàn phím => Scanner
//        output: Số đó là số...(chẵn hoặc lẻ)
//        process:
//        => dùng if-else để xử lý
//        so chan la so chia het cho 2 => number1 % 2 == 0
//        so le => (number1 % 2 == 1) hoac (number1 % 2 != 0)

        Scanner scanner = new Scanner(System.in);
//        System.out.println("Moi ban nhap so nguyen: ");
//        int number1 = scanner.nextInt();
//        if (number1 % 2 == 0) {
//            System.out.println("So " + number1 + " la so chan");
//        } else {
//            System.out.println("So " + number1 + " la so le");
//        }

//        Bai 2: Nhap so nguyen tu ban phim .Kiem tra so do la
//        so nguyen duong,nguyen am hay la so 0
//        input: So nguyen nhap tu ban phim =>Scanner
//        output: so am , so duong hoac la so 0
//        process:
//        if- elseif -else =>correct
//        if -if-if => correct
//        so nguyen duong => >0
//        so nguyen am => <0
//        so 0 => == 0

//        if (number1 > 0) {
//            System.out.println("So " + number1 + " la so nguyen duong");
//        } else if (number1 < 0) {
//            System.out.println("So " + number1 + " la so nguyen am");
//        } else {
//            System.out.println("So " + number1 + " la so 0");
//        }

//        Luu y : neu if else qua nhieu => dung switch case

//        Bai 3: tim so maximum trong 3 so
//        input: 3 so nguyen nhap tu ban phim
//        output: so maximum
//        process:
//        5 2 8
//        max
//        Flag (chon 1 so lam so maximum - so dau tien)
//        if so thu hai > max => gan max = so thu hai

//        System.out.println("Nhap so thu nhat: ");
//        int number2 = scanner.nextInt();
//        System.out.println("Nhap so thu hai: ");
//        int number3 = scanner.nextInt();
//        System.out.println("Nhap so thu ba: ");
//        int number4 = scanner.nextInt();
//
//        int maximum = number4;
//        if(number2 > maximum){
//            maximum = number2;
//        }
//        if(number3 > maximum){
//            maximum = number3;
//        }
//        System.out.println("So " + maximum + " la so lon nhat");


//        bai 4: tinh tien taxi
//        input: so km (float, double)
//        ouput:tien taxi (int)
//        process:
//        1km dau tien: 15000VND
//        tu km thu 2 tro di : 12000VND
//        tinh tien cuoc taxi voi so km nhap tu ban phim
//        vd: 3km => 15000 + 2*12000
//        vd2 : 1.2km => 15000 + 1*12000 (0.2km thu hai => 1km thu hai)
//        DEFAULT : Nhap so km > 0
//        System.out.println("Moi ban nhap so km: ");
//        float soKm = scanner.nextFloat();
//        int tienTaxi = 0;
//
////        CACH 1: if-else
////        0 < soKm <1
////        0 < soKm && soKm < 1
//        if(0.0f <= soKm && soKm <= 1.0f){
//            tienTaxi = tienTaxi + 15000;
//        }else{
////            B1: tru 1km dau tien, lam tron len (ceil) so km con lai
//            int soKmConLai = (int)Math.ceil(soKm - 1);
//            tienTaxi = 15000 + soKmConLai*12000;
//        }
//        System.out.println("Tien taxi la: " + tienTaxi);

//        cach tinh tien khac
//        int soKm1 = (int)Math.ceil(soKm);
//        if(soKm > 1){
//            int soKmConLai = soKm1 - 1;
//            int tien = soKmConLai*12000 + 15000;
//            System.out.println("Tien taxi la: " + tien);
//        }
//        if(soKm1 <= 1){
//            System.out.println("Tien taxi la: 15000");
//        }

//        vòng lặp (loop)
//        loop(3,4,7,2,9)
//        những yêu cầu liên quan đến

//        B1: tinh tong cac so tu 1-> 100
//        input: nhap so n de tinh tong tu 1 -> n
//        output: tong cac so tu 1 -> n
//        process:
//        dung for de xu ly
//        for(<dieu kien bat dau loop>; <dieu kien dung loop> ;<logic de dung vong lap>){
//        <code o day>
//        }
//        dk bat dau vong lap: iterator = i
//        dk dung vong lap: iterator <= n thi di vao vong lap
//        logic de dung vong lap : iterator = iterator + 1
        int sum = 0;
        for(int iterator = 1; iterator <= 100; iterator++){
            sum = sum + iterator;
        }
        System.out.println("Sum: " + sum);

//        B2: tinh tong cac so chan tu 1 -> 100
//        dk bat dau vong lap: iterator = 1
//        dk di vao vong lap: iterator <= n
//        logic dung vong lap: iterator = iterator + 1
        int sum1 = 0;
        for(int iterator = 1; iterator <= 100; iterator++){
            if(iterator % 2 == 0){
                sum1 = sum1 + iterator;
//                sum1 += iterator
            }
        }
        System.out.println("Tong so chan la: " + sum1);

////        cach2:
////        dk bat dau vong lap: iterator = 2
////        dk di vao vong lap: iterator <= n
////        logic dung vong lap: iterator = iterator + 2 hoac iterator += 2
////        int sum2 = 0;
////        for(int iterator = 2; iterator <= 100; iterator++) {
////            if (iterator % 2 == 0) {
////                sum2 = sum2 + iterator;
//            }
//        }

//        B3: in bang cuu chuong
//        input: nhap n voi n la bang cuu chuong thu n (vd bang cuu chuong 5)
//        output: in ra bang cuu chuong thu n
//        process:
//        for:
//        dk bat dau vong lap : iterator = 1
//        dk di vao vong lap: iterator <= 10
//        logic dung vong lap : iterator++
//        5x1=5
//        5x2=10
//        ...
//        5x10=50

        for(int i = 1; i <= 10; i++){
            System.out.println("5 x " + i + " = " + 5*i);
        }
    }
}


