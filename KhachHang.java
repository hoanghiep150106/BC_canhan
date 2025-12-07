public class KhachHang extends Nguoi {
    private String maKhachHang;
    private String cccd;

    public KhachHang(String ten, String diaChi, String sdt, String maKhachHang, String cccd) {
        super(ten, diaChi, sdt);
        this.maKhachHang = maKhachHang;
        this.cccd = cccd;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    @Override
    public boolean xacThuc() {
        return cccd != null && !cccd.isEmpty();
    }
}
