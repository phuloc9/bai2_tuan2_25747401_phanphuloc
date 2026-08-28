/**
 * 
 */
package tuan2_bai2;

import java.util.Scanner;
/**
 * 
 */
public class Test{

	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        SinhVien sv1 = new SinhVien(25747401, "Phan Phu Loc", 8.5f, 9.0f);
        SinhVien sv2 = new SinhVien(21000002, "Nguyen Van B", 7.5f, 8.0f);

        System.out.println("--- NHẬP THÔNG TIN CHO SV3 ---");
        System.out.print("Nhap ma sinh vien: ");
        int ma3 = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhap ho va ten: ");
        String ten3 = sc.nextLine();

        System.out.print("Nhap điem ly thuyet: ");
        float lt3 = sc.nextFloat();

        System.out.print("Nhap điem thuc hanh: ");
        float th3 = sc.nextFloat();

        SinhVien sv3 = new SinhVien();
        sv3.setMaSV(ma3);
        sv3.setHoTen(ten3);
        sv3.setDiemLT(lt3);
        sv3.setDiemTH(th3);

        SinhVien.tieuDe();
        System.out.println(sv1.toString());
        System.out.println(sv2.toString());
        System.out.println(sv3.toString());

       
        sc.close();

	}

}
