package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KiemTraSoDienThoai {

    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Không được chứa khoảng trắng");
        }

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai độ dài (phải gồm đúng 10 chữ số)");
        }

        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        List<String> danhSachHopLe = new ArrayList<>();
        List<String> danhSachKhongHopLe = new ArrayList<>();

        System.out.println("Nhập chuỗi các số điện thoại (phân tách bằng dấu phẩy):");
        String dauVao = s.nextLine();

        String[] mangSoDienThoai = dauVao.split(",");

        for (String sdt : mangSoDienThoai) {
            String sdtGoc = sdt.trim();

            try {
                validatePhoneNumber(sdtGoc);
                danhSachHopLe.add(sdtGoc);
            } catch (InvalidPhoneNumberLengthException e) {
                danhSachKhongHopLe.add(sdtGoc + " : " + e.getMessage());
            }
        }

        System.out.println("\nSố điện thoại hợp lệ:");
        for (String hopLe : danhSachHopLe) {
            System.out.println("- " + hopLe);
        }

        System.out.println("\nSố điện thoại không hợp lệ:");
        for (String khongHopLe : danhSachKhongHopLe) {
            System.out.println("- " + khongHopLe);
        }

        s.close();
    }
}