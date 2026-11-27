import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;

// Lop quan ly danh sach sinh vien
public class QuanLySinhVien {
    private ArrayList<SinhVien> danhSach = new ArrayList<>();
    private final String tenFile = "data/sinhvien.txt";

    public ArrayList<SinhVien> getDanhSach() {
        return danhSach;
    }

    // Them sinh vien, tra ve false neu ma sinh vien da ton tai
    public boolean themSinhVien(SinhVien sv) {
        if (timTheoMa(sv.getMaSV()) != null) {
            return false;
        }
        danhSach.add(sv);
        return true;
    }

    public SinhVien timTheoMa(String ma) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSV().equalsIgnoreCase(ma)) {
                return danhSach.get(i);
            }
        }
        return null;
    }

    public ArrayList<SinhVien> timTheoTen(String ten) {
        ArrayList<SinhVien> ketQua = new ArrayList<>();
        for (int i = 0; i < danhSach.size(); i++) {
            SinhVien sv = danhSach.get(i);
            if (sv.getHoTen().toLowerCase().contains(ten.toLowerCase())) {
                ketQua.add(sv);
            }
        }
        return ketQua;
    }

    public boolean xoaSinhVien(String ma) {
        SinhVien sv = timTheoMa(ma);
        if (sv == null) {
            return false;
        }
        danhSach.remove(sv);
        return true;
    }

    // Sap xep diem trung binh giam dan
    public void sapXepTheoDiem() {
        Collections.sort(danhSach, (sv1, sv2) -> Double.compare(sv2.getDiemTB(), sv1.getDiemTB()));
    }

    public void hienThiDanhSach() {
        hienThiDanhSach(danhSach);
    }

    public void hienThiDanhSach(ArrayList<SinhVien> ds) {
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.printf("%-10s | %-22s | %-9s | %-10s | %-8s | %7s | %-10s%n",
                "Mã SV", "Họ tên", "Giới tính", "Ngày sinh", "Lớp", "Điểm TB", "Xếp loại");
        System.out.println("----------------------------------------------------------------------------------------------");
        for (int i = 0; i < ds.size(); i++) {
            ds.get(i).hienThi();
        }
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("Tổng số: " + ds.size() + " sinh viên");
    }

    public void thongKe() {
        if (danhSach.isEmpty()) {
            System.out.println("Chưa có sinh viên nào để thống kê!");
            return;
        }

        double tongDiem = 0;
        double diemCaoNhat = danhSach.get(0).getDiemTB();
        double diemThapNhat = danhSach.get(0).getDiemTB();
        int gioi = 0;
        int kha = 0;
        int trungBinh = 0;
        int yeu = 0;
        int nam = 0;
        int nu = 0;

        for (int i = 0; i < danhSach.size(); i++) {
            SinhVien sv = danhSach.get(i);
            tongDiem += sv.getDiemTB();

            if (sv.getDiemTB() > diemCaoNhat) {
                diemCaoNhat = sv.getDiemTB();
            }
            if (sv.getDiemTB() < diemThapNhat) {
                diemThapNhat = sv.getDiemTB();
            }

            if (sv.getDiemTB() >= 8) {
                gioi++;
            } else if (sv.getDiemTB() >= 6.5) {
                kha++;
            } else if (sv.getDiemTB() >= 5) {
                trungBinh++;
            } else {
                yeu++;
            }

            if (sv.getGioiTinh().equalsIgnoreCase("Nam")) {
                nam++;
            } else {
                nu++;
            }
        }

        double diemTrungBinh = tongDiem / danhSach.size();

        System.out.println("========== THỐNG KÊ ==========");
        System.out.println("Tổng số sinh viên: " + danhSach.size());
        System.out.println("Số sinh viên nam: " + nam);
        System.out.println("Số sinh viên nữ: " + nu);
        System.out.println("Điểm trung bình cả lớp: " + String.format("%.2f", diemTrungBinh));
        System.out.println("Điểm cao nhất: " + diemCaoNhat);
        System.out.println("Điểm thấp nhất: " + diemThapNhat);
        System.out.println("Số sinh viên xếp loại Giỏi: " + gioi);
        System.out.println("Số sinh viên xếp loại Khá: " + kha);
        System.out.println("Số sinh viên xếp loại Trung bình: " + trungBinh);
        System.out.println("Số sinh viên xếp loại Yếu: " + yeu);
    }

    public void docFile() {
        File file = new File(tenFile);
        if (!file.exists()) {
            System.out.println("Chưa có file dữ liệu, bắt đầu với danh sách trống.");
            return;
        }

        danhSach.clear();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                SinhVien sv = SinhVien.fromFileString(line);
                if (sv != null) {
                    danhSach.add(sv);
                }
            }
            System.out.println("Đã đọc " + danhSach.size() + " sinh viên từ file " + tenFile);
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc file: " + e.getMessage());
        }
    }

    public void ghiFile() {
        File file = new File(tenFile);
        File thuMuc = file.getParentFile();
        if (thuMuc != null && !thuMuc.exists()) {
            thuMuc.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            for (int i = 0; i < danhSach.size(); i++) {
                bw.write(danhSach.get(i).toFileString());
                bw.newLine();
            }
            System.out.println("Đã lưu " + danhSach.size() + " sinh viên vào file " + tenFile);
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }
}
