import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int tongSoCanChia = 5;
        System.out.println("Tính trung bình năm số nhập");
        System.out.print("Vui lòng nhập số thứ nhất: ");
        int soThuNhat = Integer.parseInt(scanner.nextLine());
        System.out.print("Vui lòng nhập số thứ hai: ");
        int soThuHai = Integer.parseInt(scanner.nextLine());
        System.out.print("Vui lòng nhập số thứ ba: ");
        int soThuBa = Integer.parseInt(scanner.nextLine());
        System.out.print("Vui lòng nhập số thứ bốn: ");
        int soThuTu = Integer.parseInt(scanner.nextLine());
        System.out.print("Vui lòng nhập số thứ năm: ");
        int soThuNam = Integer.parseInt(scanner.nextLine());
        float giaTriTong = 0;
        giaTriTong += soThuNhat + soThuHai + soThuBa + soThuTu + soThuNam;
        float giaTriTB = giaTriTong / tongSoCanChia;

        System.out.println("Trung bình của 5 số nhập là: "+giaTriTB);






    }
}