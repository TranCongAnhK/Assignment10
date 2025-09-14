/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanliSinhVien;
import java.util.Scanner;
import java.util.ArrayList;
public class processor {
    public static void main(String[] args) {
        DanhSachNguoi ds = new DanhSachNguoi();
        Scanner sc = new Scanner(System.in);
        
        int n;
        do{
            System.out.println("1.Them sinh vien");
            System.out.println("2.Xuat danh sach");
            System.out.println("3.Xoa danh sach");
            System.out.println("4.Cap nhat thong tin");
            System.out.println("5.Tim kiem theo ma");
            n = sc.nextInt();
            if (n == 1){
                System.out.println("Nhap loai sinh vien: (1.Luat, 2. Ke Toan)");
                int chon = sc.nextInt();
                if (chon == 1){
                    Luat l = new Luat();
                    l.nhapThongTin();
                    ds.themSinhVien(l);
                }
                else if (chon == 2){
                    KeToan k = new KeToan();
                    k.nhapThongTin();
                    ds.themSinhVien(k);
                }
            }
            else if (n == 2){
                ds.xuatDanhSach();
            }
            else if (n == 3){
                ds.xoaDanhSach();
            }
            else if (n == 4){
                ds.capNhatThongTin();
            }
            else if (n == 5){
                System.out.println("Nhap ma sinh vien can tim: ");
                int ma = sc.nextInt();
                ds.timKiem(ma);
            }
        }while(n != 0);
    }
}
