# 📔 NHẬT KÝ THỰC HIỆN: VIBE CODING ỨNG DỤNG ANDROID

**Sinh viên:** Hoàng Văn Tài – MSSV: K235480106062 – Lớp: 59KMT
**Tên sản phẩm:** CaloFit – Máy tính BMR

---

## 🚀 Bước 1. Xây dựng ý tưởng và Prompt
**Ý tưởng:** Tạo ứng dụng tính lượng calo cơ bản (BMR) theo giới tính, cân nặng, chiều cao, tuổi bằng công thức Mifflin-St Jeor.

**Quá trình trao đổi với AI:** Tôi mô tả rõ các trường nhập liệu, công thức tính, yêu cầu Material Design và xử lý lỗi nhập liệu. Sau khi tinh chỉnh, tôi có prompt hoàn chỉnh:

> *"Hãy đóng vai lập trình viên Android chuyên nghiệp. Viết mã nguồn hoàn chỉnh cho ứng dụng tính BMR bằng Kotlin, XML Layout. Giao diện gồm RadioButton chọn giới tính, EditText nhập cân nặng/chiều cao/tuổi. Dùng công thức Mifflin-St Jeor. Xử lý lỗi nhập liệu bằng Toast. Output đầy đủ AndroidManifest.xml, activity_main.xml, MainActivity.kt, build.gradle.kts và README.md."*

<img src="images/01-y-tuong-prompt.png" width="600" alt="Prompt xây dựng ý tưởng">

---

## 🤖 Bước 2. Sinh mã nguồn bằng Google AI Studio
Dán prompt vào **Google AI Studio**, AI sinh toàn bộ mã nguồn: giao diện `activity_main.xml` (Material Design, hỗ trợ Dark/Light), logic `MainActivity.kt` (công thức Mifflin-St Jeor + kiểm tra lỗi), và file `README.md`.

<img src="images/02-aistudio-sinh-code.png" width="600" alt="AI Studio sinh code">

---

## 📦 Bước 3. Push mã nguồn lên GitHub
Tạo repo **`CaloFit-BMR-Calculator`** (Public). Dùng Terminal trong Android Studio chạy `git init → git add . → git commit → git remote add origin → git push -u origin main`. Đẩy toàn bộ mã nguồn lên GitHub thành công.

<img src="images/03-push-github.png" width="600" alt="Repo GitHub sau khi push">

---

## 🛠️ Bước 4. Biên dịch bằng Android Studio
Mở project trong **Android Studio**, chờ **Gradle Sync** hoàn tất, nhấn **Run**. Quá trình build diễn ra thành công, không lỗi cú pháp.

<img src="images/04-android-studio-build.png" width="600" alt="Android Studio build">

---

## 📱 Bước 5. Chạy thử ứng dụng
Chạy trên **máy ảo Pixel 7 (API 37)**.
- **Test:** Nam, 56kg, 168cm, 21 tuổi → bấm "Tính BMR" → kết quả **1510 kcal/ngày** (đúng công thức: 10×56 + 6.25×168 − 5×21 + 5 = 1510). ✅
- **Test lỗi:** để trống dữ liệu → hiện Toast báo nhập lại. ✅

Ứng dụng chạy mượt, giao diện đúng kỳ vọng.

<img src="images/05-app-chay-tren-dien-thoai.png" width="300" alt="CaloFit chạy trên máy ảo">

---

## 📊 Kết luận
Qua bài tập, tôi đã dùng AI biến ý tưởng thành ứng dụng Android chạy được. Vibe coding giúp tiết kiệm thời gian code thủ công, tập trung vào thiết kế prompt và kiểm thử. Sản phẩm đáp ứng đầy đủ yêu cầu đề bài.
