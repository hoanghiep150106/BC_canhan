public abstract class Phong {
    private String soPhong;
    private boolean trangThai; // true: đã thuê, false: trống
    private double giaCoBan;

    public Phong(String soPhong, double giaCoBan) {
        this.soPhong = soPhong;
        this.giaCoBan = giaCoBan;
        this.trangThai = false;
    }

    public String getSoPhong() {
        return soPhong;
    }

    public double getGiaCoBan() {
        return giaCoBan;
    }

    public boolean isTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }

    public abstract double tinhTienThue(int soNgay);

    @Override
    public String toString() {
        return "Phong: " + soPhong + " | Gia: " + String.format("%,.0f", giaCoBan) +
                " | Trang thai: " + (trangThai ? "Dang thue" : "Trong");
    }
}