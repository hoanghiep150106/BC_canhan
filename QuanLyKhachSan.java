import java.util.ArrayList;
import java.util.List;

public class QuanLyKhachSan {
    private List<Phong> dsPhong;
    private List<DatPhong> dsDonDat;

    public QuanLyKhachSan() {
        this.dsPhong = new ArrayList<>();
        this.dsDonDat = new ArrayList<>();
    }

    public void themPhong(Phong p) {
        dsPhong.add(p);
    }

    public Phong timPhong(String soPhong) {
        for (Phong p : dsPhong) {
            if (p.getSoPhong().equalsIgnoreCase(soPhong)) {
                return p;
            }
        }
        return null;
    }

    public void hienThiPhongTrong() {
        System.out.println("\n--- DANH SACH PHONG TRONG ---");
        boolean coPhongTrong = false;
        for (Phong p : dsPhong) {
            if (!p.isTrangThai()) {
                System.out.println(p.toString());
                coPhongTrong = true;
            }
        }
        if (!coPhongTrong)
            System.out.println("Da het phong!");
    }

    public void datPhong(KhachHang kh, String soPhong, int soNgay) {
        Phong p = timPhong(soPhong);
        if (p == null) {
            System.out.println("Loi: Khong tim thay so phong nay!");
            return;
        }
        if (p.isTrangThai()) {
            System.out.println("Loi: Phong nay đa co nguoi thue!");
            return;
        }

        DatPhong don = new DatPhong(kh, p, soNgay);
        dsDonDat.add(don);

        p.setTrangThai(true);

        System.out.println("Dat phong thanh cong cho khach: " + kh.getTen());
    }

    public void traPhong(String soPhong) {
        Phong p = timPhong(soPhong);
        if (p != null && p.isTrangThai()) {
            p.setTrangThai(false);

            for (int i = dsDonDat.size() - 1; i >= 0; i--) {
                System.out.println("Da tra phong " + soPhong + " thanh cong.");
                return;
            }
        } else {
            System.out.println("Phong khong ton tai hoac chua đuoc thue.");
        }
    }

    public void inDoanhThu() {
        System.out.println("\n=== BAO CAO DOANH THU ===");
        double tongDoanhThu = 0;
        for (DatPhong dp : dsDonDat) {
            dp.inHoaDon();
        }
    }
}