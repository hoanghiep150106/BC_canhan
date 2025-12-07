public abstract class Nguoi {
    private String ten;
    private String diaChi;
    private String sdt;

    public Nguoi(String ten, String diaChi, String sdt) {
        this.ten = ten;
        this.diaChi = diaChi;
        this.sdt = sdt;
    }

    public String getTen() {
        return ten;
    }

    public abstract boolean xacThuc();
}
