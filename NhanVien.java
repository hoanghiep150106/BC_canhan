public class NhanVien extends Nguoi {
    private String maNhanVien;
    private String matKhau;

    public NhanVien(String ten, String diaChi, String sdt, String maNhanVien, String matKhau) {
        super(ten, diaChi, sdt);
        this.maNhanVien = maNhanVien;
        this.matKhau = matKhau;
    }

    @Override
    public boolean xacThuc() {
        return "admin123".equals(matKhau);
    }

    public void quanLyDatPhong() {
        System.out.println("Nhan vien " + getTen() + " dang quan ly dat phong.");
    }
}