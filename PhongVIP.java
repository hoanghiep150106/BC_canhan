public class PhongVIP extends Phong {
    private double tiLeGiamGia;

    public PhongVIP(String soPhong, double giaCoBan, double tiLeGiamGia) {
        super(soPhong, giaCoBan);
        this.tiLeGiamGia = tiLeGiamGia;
    }

    @Override
    public double tinhTienThue(int soNgay) {
        double tong = getGiaCoBan() * soNgay;
        return tong - (tong * tiLeGiamGia);
    }

    @Override
    public String toString() {
        return super.toString() + " | Loai: VIP (Giam " + (tiLeGiamGia * 100) + "%)";
    }

}
