# Phần mềm quản lý sinh viên (Java)

Bài tập môn Lập trình hướng đối tượng: xây dựng chương trình quản lý sinh viên bằng Java, chạy trên cửa sổ dòng lệnh.

**Sinh viên thực hiện:** ................  
**Lớp:** ................  
**Mã sinh viên:** ................

## Chức năng

- Thêm sinh viên mới (kiểm tra trùng mã sinh viên)
- Hiển thị danh sách sinh viên
- Tìm kiếm sinh viên theo mã hoặc theo tên
- Sửa thông tin sinh viên
- Xóa sinh viên (có xác nhận trước khi xóa)
- Sắp xếp danh sách theo điểm trung bình giảm dần
- Thống kê: số lượng nam/nữ, điểm cao nhất, điểm thấp nhất, điểm trung bình cả lớp, số sinh viên theo xếp loại
- Đọc/ghi dữ liệu từ file `data/sinhvien.txt` (tự động lưu khi thoát)

## Cấu trúc thư mục

```
QLSV/
├── src/
│   ├── Main.java              # Chương trình chính, hiển thị menu
│   ├── SinhVien.java          # Lớp đối tượng sinh viên
│   └── QuanLySinhVien.java    # Các chức năng quản lý
├── data/
│   └── sinhvien.txt           # File dữ liệu mẫu
├── run.sh                     # Script chạy trên macOS/Linux
├── run.bat                    # Script chạy trên Windows
└── README.md
```

## Cách chạy chương trình

### Cách 1: Chạy bằng script

macOS/Linux:

```bash
chmod +x run.sh
./run.sh
```

Windows: nhấn đúp chuột vào file `run.bat`.

### Cách 2: Chạy bằng dòng lệnh

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

Nếu máy chưa cài Java, cài JDK 8 trở lên trước. Trên macOS có thể cài bằng Homebrew:

```bash
brew install openjdk
export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
```

Script `run.sh` sẽ tự tìm JDK cài bằng Homebrew nếu `javac` chưa có trong PATH.

### Cách 3: Chạy bằng IDE

Mở thư mục dự án bằng Eclipse, IntelliJ IDEA hoặc NetBeans, sau đó chạy file `Main.java`.

## File dữ liệu

Dữ liệu được lưu trong `data/sinhvien.txt`, mỗi dòng là một sinh viên theo định dạng:

```
maSV|hoTen|gioiTinh|ngaySinh|lop|diemTB
```

Ví dụ:

```
SV001|Nguyễn Văn An|Nam|15/03/2005|CNTT1|8.5
```

Nếu muốn bắt đầu với danh sách trống, xóa nội dung file này (hoặc xóa cả file) rồi chạy lại chương trình.

## Ghi chú

- Yêu cầu JDK 8 trở lên.
- Chương trình dùng `Scanner` để nhập dữ liệu, có kiểm tra dữ liệu nhập vào (không để trống, điểm từ 0 đến 10, ngày sinh đúng dạng `dd/MM/yyyy`).
- Dữ liệu được lưu tự động khi chọn `0. Thoát` hoặc chọn chức năng `8. Lưu danh sách ra file`.
