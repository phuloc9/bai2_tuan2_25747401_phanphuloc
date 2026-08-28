/**
 * 
 */
package tuan2_bai2;

import java.util.Scanner;

/**
 * 
 */
public class SinhVien {
	
	private int maSV;
    private String hoTen;
    private float diemLT;
    private float diemTH;
 
	/**
	 * @return the maSV
	 */
	public int getMaSV() {
		return maSV;
	}

	/**
	 * @param maSV the maSV to set
	 * @throws Exception 
	 */
	public void setMaSV(int ma) throws Exception {
		if (ma > 0) {
			this.maSV = ma;
		} else {
			throw new Exception("Loi ma > 0");
		}
		
	}

	/**
	 * @return the hoTen
	 */
	public String getHoTen() {
		return hoTen;
	}

	/**
	 * @param hoTen the hoTen to set
	 */
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	/**
	 * @return the diemLT
	 */
	public float getDiemLT() {
		return diemLT;
	}

	/**
	 * @param diemLT the diemLT to set
	 */
	public void setDiemLT(float diemLT) {
		this.diemLT = diemLT;
	}

	/**
	 * @return the diemTH
	 */
	public float getDiemTH() {
		return diemTH;
	}

	/**
	 * @param diemTH the diemTH to set
	 */
	public void setDiemTH(float diemTH) {
		this.diemTH = diemTH;
	}

	
	/**
	 * @param maSV
	 * @param hoTen
	 * @param diemLT
	 * @param diemTH
	 */
	public SinhVien() {
		
		this.maSV = 1;
		this.hoTen = "chua co";
		this.diemLT = 0.0f;
		this.diemTH = 0.0f;
	}

	public SinhVien(int ma, String hoTen, float diemLT, float diemTH) throws Exception {
		
		if (ma > 0) {
			this.maSV = ma;
		} else {
			throw new Exception("Loi ma > 0");
		}
		this.hoTen = hoTen;
		this.diemLT = diemLT;
		this.diemTH = diemTH;
	}
	
	public double getDiemTB() {
		return (getDiemLT()+getDiemTH())/2;
	}
	
	public static final void tieuDe() {
		for (int i = 0; i < 62; i++) {
			System.out.printf("-");
		}
		System.out.println();
		String s="";
		s = s+s.format("|%10s|%10s|%10s|%10s|%10s|", "ma sinh vien","ho ten", "Diem Ly Thuyet", "Diem TH", "Diem TB");
		System.out.println(s);
		for (int i = 0; i < 62; i++) {
			System.out.printf("-");
		}
		System.out.println();
	}
	
	public String toString() {
		String s="";
		s = s+s.format("|%10s|%10s|%10s|%10s|%10s|", getMaSV(),getHoTen(), getDiemLT(), getDiemTH(), getDiemTB());
		return s;
		
	}
	/**
	 * @param args
	 * @throws Exception 
	 */
	
	public static SinhVien  nhap() throws Exception {
		Scanner sc = new Scanner(System.in);
		int maSV;
	    String hoTen;
	    float diemLT;
	    float diemTH;
	    System.out.println("Nhap ma sinh vien:");
	    maSV = sc.nextInt();
	    sc.nextLine();
	    System.out.println("Nhap ho ten:");
	    hoTen = sc.nextLine();
	    System.out.println("Nhap Diem Ly Thuyet:");
	    diemLT = sc.nextFloat();
	    System.out.println("Nhap diem TH:");
	    diemTH = sc.nextFloat();
		SinhVien s = new SinhVien(maSV, hoTen, diemLT, diemTH);
		return s;
	}
	public static void xuat(SinhVien s) {
		tieuDe();
		System.out.println(s.toString());
	}
	public static void main(String[] args) throws Exception {
		tieuDe();
		SinhVien s1 = new SinhVien(2, "nguyen van a", 9, 9);
		System.out.println(s1.toString());
		
		System.out.println("Nhap tu ban phim");
		
		
		tieuDe();
		xuat(nhap());
		// TODO Auto-generated method stub
   
	}

}
