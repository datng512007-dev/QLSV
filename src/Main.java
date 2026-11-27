import java.util.ArrayList;
import java.util.Scanner;

/*
 * BÀI TẬP: QUẢN LÝ SINH VIÊN
 * Sinh viên thực hiện: ................
 * Lớp: ................
 */
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static QuanLySinhVien quanLy = new QuanLySinhVien();

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("      CHƯƠNG TRÌNH QUẢN LÝ SINH VIÊN");
        System.out.println("==========================================");
        quanLy.docFile();

        // Hien thi menu va xu ly lua chon cua nguoi dung
        int luaChon;
        do {
            hienThiMenu();
            luaChon = nhapSoNguyen("Nhập lựa chọn: ");

            switch (luaChon) {
                case 1:
                    themSinhVien();
                    break;
                case 2:
                    System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
                    quanLy.hienThiDanhSach();
                    break;
                case 3:
                    timKiemSinhVien();
                    break;
                case 4:
                    suaSinhVien();
                    break;
                case 5:
                    xoaSinhVien();
                    break;
                case 6:
                    sapXepSinhVien();
                    break;
                case 7:
                    quanLy.thongKe();
                    break;
                case 8:
                    quanLy.ghiFile();
                    break;
                case 0:
                    quanLy.ghiFile();
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        } while (luaChon != 0);

        sc.close();
    }

    private static void hienThiMenu() {
        System.out.println("\n========== QUẢN LÝ SINH VIÊN ==========");
        System.out.println("1. Thêm sinh viên");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("3. Tìm kiếm sinh viên");
        System.out.println("4. Sửa thông tin sinh viên");
        System.out.println("5. Xóa sinh viên");
        System.out.println("6. Sắp xếp theo điểm trung bình");
        System.out.println("7. Thống kê");
        System.out.println("8. Lưu danh sách ra file");
        System.out.println("0. Thoát");
        System.out.println("======================================");
    }

    private static void themSinhVien() {
        System.out.println("\n--- THÊM SINH VIÊN ---");

        String maSV;
        while (true) {
            maSV = nhapChuoi("Nhập mã sinh viên: ");
            if (quanLy.timTheoMa(maSV) != null) {
                System.out.println("Mã sinh viên này đã tồn tại, vui lòng nhập lại!");
            } else {
                break;
            }
        }

        String hoTen = nhapChuoi("Nhập họ tên: ");
        String gioiTinh = nhapGioiTinh();
        String ngaySinh = nhapNgaySinh();
        String lop = nhapChuoi("Nhập lớp: ");
        double diemTB = nhapDiem();

        SinhVien sv = new SinhVien(maSV, hoTen, gioiTinh, ngaySinh, lop, diemTB);
        quanLy.themSinhVien(sv);
        System.out.println("Thêm sinh viên thành công!");
    }

    private static void timKiemSinhVien() {
        System.out.println("\n--- TÌM KIẾM SINH VIÊN ---");
        System.out.println("1. Tìm theo mã sinh viên");
        System.out.println("2. Tìm theo tên");
        int chon = nhapSoNguyen("Nhập lựa chọn: ");

        if (chon == 1) {
            String ma = nhapChuoi("Nhập mã sinh viên cần tìm: ");
            SinhVien sv = quanLy.timTheoMa(ma);
            if (sv == null) {
                System.out.println("Không tìm thấy sinh viên có mã " + ma);
            } else {
                ArrayList<SinhVien> ketQua = new ArrayList<>();
                ketQua.add(sv);
                quanLy.hienThiDanhSach(ketQua);
            }
        } else if (chon == 2) {
            String ten = nhapChuoi("Nhập tên cần tìm: ");
            ArrayList<SinhVien> ketQua = quanLy.timTheoTen(ten);
            if (ketQua.isEmpty()) {
                System.out.println("Không tìm thấy sinh viên nào!");
            } else {
                quanLy.hienThiDanhSach(ketQua);
            }
        } else {
            System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    private static void suaSinhVien() {
        System.out.println("\n--- SỬA THÔNG TIN SINH VIÊN ---");
        String ma = nhapChuoi("Nhập mã sinh viên cần sửa: ");
        SinhVien sv = quanLy.timTheoMa(ma);

        if (sv == null) {
            System.out.println("Không tìm thấy sinh viên có mã " + ma);
            return;
        }

        System.out.println("Thông tin hiện tại:");
        ArrayList<SinhVien> tam = new ArrayList<>();
        tam.add(sv);
        quanLy.hienThiDanhSach(tam);

        System.out.println("Nhập thông tin mới:");
        String hoTen = nhapChuoi("Họ tên: ");
        String gioiTinh = nhapGioiTinh();
        String ngaySinh = nhapNgaySinh();
        String lop = nhapChuoi("Lớp: ");
        double diemTB = nhapDiem();

        sv.setHoTen(hoTen);
        sv.setGioiTinh(gioiTinh);
        sv.setNgaySinh(ngaySinh);
        sv.setLop(lop);
        sv.setDiemTB(diemTB);

        System.out.println("Cập nhật thông tin thành công!");
    }

    private static void xoaSinhVien() {
        System.out.println("\n--- XÓA SINH VIÊN ---");
        String ma = nhapChuoi("Nhập mã sinh viên cần xóa: ");
        SinhVien sv = quanLy.timTheoMa(ma);

        if (sv == null) {
            System.out.println("Không tìm thấy sinh viên có mã " + ma);
            return;
        }

        System.out.println("Sinh viên cần xóa: " + sv.getHoTen() + " - " + sv.getMaSV());
        System.out.print("Bạn có chắc muốn xóa? (y/n): ");
        String traLoi = sc.nextLine().trim();

        if (traLoi.equalsIgnoreCase("y")) {
            quanLy.xoaSinhVien(ma);
            System.out.println("Đã xóa sinh viên!");
        } else {
            System.out.println("Đã hủy xóa.");
        }
    }

    private static void sapXepSinhVien() {
        if (quanLy.getDanhSach().isEmpty()) {
            System.out.println("Danh sách trống, không có gì để sắp xếp!");
            return;
        }

        quanLy.sapXepTheoDiem();
        System.out.println("Đã sắp xếp theo điểm trung bình giảm dần.");
        quanLy.hienThiDanhSach();
    }

    // Cac ham nhap du lieu, co kiem tra du lieu nhap vao
    private static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    private static double nhapDiem() {
        while (true) {
            try {
                System.out.print("Nhập điểm trung bình: ");
                double diem = Double.parseDouble(sc.nextLine().trim());
                if (diem < 0 || diem > 10) {
                    System.out.println("Điểm phải nằm trong khoảng 0 đến 10!");
                } else {
                    return diem;
                }
            } catch (NumberFormatException e) {
                System.out.println("Điểm phải là số!");
            }
        }
    }

    private static String nhapChuoi(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Không được để trống!");
        }
    }

    private static String nhapGioiTinh() {
        while (true) {
            System.out.print("Nhập giới tính (Nam/Nữ): ");
            String s = sc.nextLine().trim();
            if (s.equalsIgnoreCase("nam")) {
                return "Nam";
            }
            if (s.equalsIgnoreCase("nu") || s.equalsIgnoreCase("nữ")) {
                return "Nữ";
            }
            System.out.println("Chỉ nhập Nam hoặc Nữ!");
        }
    }

    private static String nhapNgaySinh() {
        while (true) {
            System.out.print("Nhập ngày sinh (dd/MM/yyyy): ");
            String s = sc.nextLine().trim();
            if (s.matches("\\d{2}/\\d{2}/\\d{4}")) {
                return s;
            }
            System.out.println("Ngày sinh không đúng định dạng dd/MM/yyyy!");
        }
    }
}
