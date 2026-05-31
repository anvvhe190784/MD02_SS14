package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class KiemTraSoNguyenTo {

    public static boolean laSoNguyenTo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try {
            System.out.print("Nhập vào một số nguyên: ");
            int soNguoiDungNhap = s.nextInt();

            if (soNguoiDungNhap <= 0) {
                System.out.println("Lỗi: Số nhập vào không hợp lệ để kiểm tra số nguyên tố (phải lớn hơn 0).");
            } else {
                if (laSoNguyenTo(soNguoiDungNhap)) {
                    System.out.println(soNguoiDungNhap + " là số nguyên tố.");
                } else {
                    System.out.println(soNguoiDungNhap + " không phải là số nguyên tố.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Định dạng dữ liệu không hợp lệ, vui lòng chỉ nhập số nguyên!");
        } finally {
            s.close();
        }
    }
}