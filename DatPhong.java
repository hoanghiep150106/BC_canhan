public class DatPhong {
    private KhachHang khachHang;
    private Phong phong;
    private int soNgayThue;

    public DatPhong(KhachHang khachHang, Phong phong, int soNgayThue) {
        this.khachHang = khachHang;
        this.phong = phong;
        this.soNgayThue = soNgayThue;
    }

    public void inHoaDon() {
        System.out.println("--- HOA DON ---");
        System.out.println("Khach hang: " + khachHang.getTen());
        System.out.println("Phong so: " + phong.getSoPhong());

        double thanhTien = phong.tinhTienThue(soNgayThue);

        System.out.println("So ngay: " + soNgayThue);
        System.out.println("Thanh tien: " + String.format("%,.0f", thanhTien) + " VND");
        System.out.println("----------------");
    }
}