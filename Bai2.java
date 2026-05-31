package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChuyenDoiChuoiVaXuLyNgoaiLe {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        List<Integer> danhSachSoHopLe = new ArrayList<>();
        int soChuoiKhongHopLe = 0;

        System.out.println("Nhập các chuỗi (nhập 'exit' để kết thúc):");

        while (true) {
            System.out.print("Nhập chuỗi: ");
            String chuoiNhap = s.nextLine().trim();

            if (chuoiNhap.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int soHopLe = Integer.parseInt(chuoiNhap);
                danhSachSoHopLe.add(soHopLe);
            } catch (NumberFormatException e) {
                soChuoiKhongHopLe++;
            }
        }

        System.out.println("\n--- Kết quả thống kê ---");
        System.out.println("Số chuỗi hợp lệ: " + danhSachSoHopLe.size());
        System.out.println("Số chuỗi không hợp lệ: " + soChuoiKhongHopLe);
        System.out.println("Danh sách số nguyên hợp lệ: " + danhSachSoHopLe);

        s.close();
    }
}