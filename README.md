# 📱 CaloFit – Máy tính BMR (Lượng calo tiêu thụ cơ bản)

> Bài tập số 2: Vibe coding ứng dụng Android với AI Studio
> Học phần Phát triển ứng dụng trên thiết bị di động (Android) – Mã TEE0419 – Lớp 59KMT

## 👤 Thông tin tác giả
| Họ và tên | Mã số sinh viên | Lớp |
|-----------|-----------------|-----|
| Hoàng Văn Tài | K235480106062 | 59KMT |

## 💡 Ý tưởng
Ứng dụng giúp người dùng tính **BMR (Basal Metabolic Rate)** – lượng calo tối thiểu cơ thể cần mỗi ngày khi nghỉ ngơi, dựa trên **giới tính, cân nặng, chiều cao và tuổi**. Hữu ích cho người tập gym, ăn kiêng, kiểm soát dinh dưỡng.

## ⚙️ Công nghệ & công cụ
- **Ngôn ngữ:** Kotlin
- **UI:** XML Layout + Material Design (hỗ trợ Dark/Light mode)
- **Sinh mã nguồn:** Google AI Studio (vibe coding)
- **Quản lý code:** GitHub
- **Biên dịch & chạy:** Android Studio (Emulator Pixel 7)

## 🧮 Công thức – Mifflin-St Jeor
- **Nam:** `BMR = 10×cân nặng + 6.25×chiều cao − 5×tuổi + 5`
- **Nữ:** `BMR = 10×cân nặng + 6.25×chiều cao − 5×tuổi − 161`

## 🧭 Chức năng chính
1. Chọn giới tính (Nam / Nữ) bằng RadioButton.
2. Nhập cân nặng (kg), chiều cao (cm), tuổi.
3. Bấm **"Tính BMR"** → hiển thị kết quả kèm đơn vị kcal/ngày.
4. Kiểm tra dữ liệu hợp lệ, hiện Toast báo lỗi nếu nhập trống/sai.

## 📸 Ảnh ứng dụng
<img src="images/05-app-chay-tren-dien-thoai.png" width="300" alt="Giao diện CaloFit">

## 🗂️ Nhật ký thực hiện
Xem chi tiết quá trình vibe coding tại ➜ [**nhatky.md**](./nhatky.md)
