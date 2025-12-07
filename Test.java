import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        QuanLyKhachSan quanLy = new QuanLyKhachSan();
        Scanner sc = new Scanner(System.in);

        quanLy.themPhong(new PhongThuong("P101", 500000));
        quanLy.themPhong(new PhongThuong("P102", 500000));
        quanLy.themPhong(new PhongVIP("VIP01", 2000000, 0.2));
        quanLy.themPhong(new PhongVIP("VIP02", 2500000, 0.3));

        int chon;
        do {
            System.out.println("\n=== HE THONG QUAN LY KHACH SAN ===");
            System.out.println("1. Xem danh sach phong trong");
            System.out.println("2. Dat phong");
            System.out.println("3. Tra phong");
            System.out.println("4. Xem lich su/Doanh thu");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    quanLy.hienThiPhongTrong();
                    break;
                case 2:
                    System.out.println("\n--- ĐAT PHONG ---");
                    System.out.print("Nhap ten khach hang: ");
                    String ten = sc.nextLine();
                    System.out.print("Nhap CCCD: ");
                    String cccd = sc.nextLine();
                    KhachHang kh = new KhachHang(ten, "N/A", "N/A", "KH_AUTO", cccd);

                    if (kh.xacThuc()) {
                        System.out.print("Nhap so phong muon thue: ");
                        String soPhong = sc.nextLine();
                        System.out.print("Nhap so ngay thue: ");
                        int soNgay = sc.nextInt();
                        quanLy.datPhong(kh, soPhong, soNgay);
                    } else {
                        System.out.println("Loi: CCCD không hợp lệ!");
                    }
                    break;
                case 3:
                    System.out.print("Nhap so phong can tra: ");
                    String pTra = sc.nextLine();
                    quanLy.traPhong(pTra);
                    break;
                case 4:
                    quanLy.inDoanhThu();
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    break;
                default:
                    System.out.println("Chuc nang khong hop le.");
            }
        } while (chon != 0);

        sc.close();
    }
}