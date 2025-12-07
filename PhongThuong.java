public class PhongThuong extends Phong {
    public PhongThuong(String soPhong, double giaCoBan) {
        super(soPhong, giaCoBan);
    }

    @Override
    public double tinhTienThue(int soNgay) {
        return getGiaCoBan() * soNgay;
    }
}
