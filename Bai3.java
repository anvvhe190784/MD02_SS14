package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class RutTienATM {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        long soDuHienTai = 1000000;
        final long SO_DU_TOI_THIEU = 50000;

        System.out.println("--- MÔ PHỎNG GIAO DỊCH ATM ---");
        System.out.println("Số dư hiện tại của bạn: " + soDuHienTai + " đồng");
        System.out.print("Nhập số tiền bạn muốn rút: ");

        try {
            long soTienRut = s.nextLong();

            if (soTienRut > soDuHienTai) {
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
            }
            else if (soDuHienTai - soTienRut < SO_DU_TOI_THIEU) {
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            }
            else if (soTienRut <= 0) {
                System.out.println("Lỗi: Số tiền rút không hợp lệ!");
            }
            else {
                soDuHienTai -= soTienRut;
                System.out.println("\n>> Giao dịch thành công!");
                System.out.println("- Số tiền đã rút: " + soTienRut + " đồng");
                System.out.println("- Số dư còn lại trong tài khoản: " + soDuHienTai + " đồng");
            }

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        } finally {
            s.close();
        }
    }
}