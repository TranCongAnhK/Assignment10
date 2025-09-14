/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanliSinhVien;
    import java.util.Scanner;
    import java.util.ArrayList;
public class DanhSachNguoi {
    ArrayList <SinhVien> ds = new ArrayList<>();
    
    public void themSinhVien(SinhVien sv){
        ds.add(sv);
        
    }
    
    public void capNhatThongTin(){
        Scanner sc = new Scanner (System.in);
        System.out.println("Nhap ma sinh vien can cap nhat: ");
        int ma = sc.nextInt();
        for (SinhVien sv : ds){ 
            int maMoi = sv.getMaSinhVien();
            if(ma == maMoi){
                sv.update();
            }
        }
    }
    
    public void xoaDanhSach(){
        ds.clear();
    }
    
    public void timKiem(int ma){
        for (SinhVien sv : ds){
            if (ma == sv.getMaSinhVien()){
                System.out.println(sv);
            }
            else {
                System.out.println("Khong tim thay");
            }
        }
    }
    
    public void xuatDanhSach(){
        System.out.println("------DANH SACH-----");
        if (ds.isEmpty()){
            System.out.println("Danh sach trong");
        }
        else{
            for (SinhVien sv : ds){
                System.out.println(sv);
            }
        }
    }

    
}
