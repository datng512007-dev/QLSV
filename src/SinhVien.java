// Lop doi tuong sinh vien
public class SinhVien {
    private String maSV;
    private String hoTen;
    private String gioiTinh;
    private String ngaySinh;
    private String lop;
    private double diemTB;

    public SinhVien() {
    }

    public SinhVien(String maSV, String hoTen, String gioiTinh, String ngaySinh, String lop, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.lop = lop;
        this.diemTB = diemTB;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public double getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(double diemTB) {
        this.diemTB = diemTB;
    }

    // Xep loai dua vao diem trung binh
    public String getXepLoai() {
        if (diemTB >= 8) {
            return "Giỏi";
        } else if (diemTB >= 6.5) {
            return "Khá";
        } else if (diemTB >= 5) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }

    // Chuyen thong tin sinh vien thanh 1 dong de ghi vao file
    public String toFileString() {
        return maSV + "|" + hoTen + "|" + gioiTinh + "|" + ngaySinh + "|" + lop + "|" + diemTB;
    }

    // Doc 1 dong trong file va tao ra doi tuong sinh vien
    public static SinhVien fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 6) {
            return null;
        }

        try {
            String maSV = parts[0].trim();
            String hoTen = parts[1].trim();
            String gioiTinh = parts[2].trim();
            String ngaySinh = parts[3].trim();
            String lop = parts[4].trim();
            double diemTB = Double.parseDouble(parts[5].trim());
            return new SinhVien(maSV, hoTen, gioiTinh, ngaySinh, lop, diemTB);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void hienThi() {
        System.out.printf("%-10s | %-22s | %-9s | %-10s | %-8s | %7.2f | %-10s%n",
                maSV, hoTen, gioiTinh, ngaySinh, lop, diemTB, getXepLoai());
    }
}
