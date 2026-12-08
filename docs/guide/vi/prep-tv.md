# Bật ADB bằng tay (khi cần)

Không bắt buộc, và thường không cần làm: TV Setup tự mở chỗ bật. Chưa bật ADB thì app điện thoại và app máy tính vẫn bấm phím được. Bật ADB để có thêm hình TV, app, tệp, hẹn giờ.

1. **Tự động (dễ nhất):** [cài TV Setup](install-tv.md) rồi mở. App mở thẳng Tùy chọn nhà phát triển, kể cả khi TV giấu Cài đặt. Bật **Gỡ lỗi ADB**, quay lại, chọn **Kết nối → Kết nối lại**.
2. **Không thấy Tùy chọn nhà phát triển?** Trang báo “không dùng được”? Tự làm: **Tùy chọn thiết bị (Google TV: Hệ thống) → Giới thiệu**, OK 7 lần vào **Bản dựng**, rồi bật **Gỡ lỗi ADB**.
3. **Chromecast với Google TV / Google TV Streamer:** **Hệ thống → Giới thiệu**, bấm OK 7 lần vào **Bản dựng Android TV OS**; rồi **Hệ thống → Tùy chọn nhà phát triển → Gỡ lỗi USB**.
4. **Box nhà mạng (FPT, Viettel…):** đừng bấm 7 lần, box có thể đòi mật khẩu hoặc khóa máy. Cài TV Setup trước, app mở thẳng Tùy chọn nhà phát triển.
5. **TCL (bản Trung Quốc) không có Tùy chọn nhà phát triển?** Vào **Cài đặt → Giới thiệu**, bấm **Lên, Xuống, Trái, Phải** nhiều vòng tới khi hiện “ADB: địa chỉ:cổng”. Lần nào cần cũng phải làm lại.
6. **Bản dựng đòi mật khẩu** (box FPT Play…)? Cài TV Setup, nó mở thẳng chỗ bật. Vẫn kẹt: **🧭 Bật ADB giúp tôi**, hoặc bỏ qua, [phím vẫn dùng được](nokeys.md).

> 📡 TV chỉ có **Gỡ lỗi không dây** (Android 11 trở lên)? Không cần Gỡ lỗi ADB: mở trang web của TV, bấm **📡 Ghép bằng Gỡ lỗi không dây**, làm theo [hướng dẫn](wireless.md).

> 🛡 **NVIDIA SHIELD:** trong Tùy chọn nhà phát triển bật thêm **Gỡ lỗi mạng** (Network debugging), rồi chọn **Reconnect**.

> 🔥 **Fire TV:** ADB đã bật mà TV Setup vẫn báo không nối được? Amazon chặn app trên TV dùng ADB của chính nó; dùng app điện thoại hoặc máy tính.

> 🔐 TV Setup báo “TV đang hỏi Cho phép gỡ lỗi USB?”: ADB đã bật, chỉ cần tích **Luôn cho phép** trên TV rồi chọn OK.

> 📡 Nên bật thêm: **Mạng & Internet → Khởi động từ xa** (Remote start), để bật TV từ xa.

> 💡 Địa chỉ TV: TV Setup hiện sẵn. Tự tìm: **Cài đặt → Mạng & Internet** → bấm tên Wi-Fi, dạng `192.168.1.20`. Tên các mục có thể khác chút tùy hãng.

| TV bán ở Trung Quốc | Bật ADB (menu đổi theo bản phần mềm) |
| --- | --- |
| Xiaomi / Redmi MFTP0, MFTR0 | **Cài đặt → Giới thiệu**, bấm OK 7 lần vào **产品型号** (model). Rồi **账号与安全** (Tài khoản & Bảo mật) → **ADB 调试** → **允许** (cho phép). TV hỏi **允许USB调试** lần nối đầu. |
| Xiaomi MFFU0, ASTP0, MTEQ0 | ADB mạng **đóng lại mỗi lần khởi động lại** (chờ máy thì không sao). Bật lại sau mỗi lần cắt điện. |
| TCL / FFalcon 雷鸟 R34A0, Q10G Pro | **Cài đặt → Hệ thống → 本机信息** (thông tin máy), bấm **Lên Xuống Trái Phải** 2–3 vòng tới khi hiện công tắc ADB ở cuối. Giữ qua các lần khởi động lại. |
| FFalcon R34A0, 65S585C Pro, TCL Q10G Pro | Firmware **chặn cài app qua ADB** dù ADB đã bật. |
| TCL MT9655 TQ, Android 14 | Không có Tùy chọn nhà phát triển lẫn Gỡ lỗi không dây. Cách duy nhất từng ghi nhận: cáp USB nối máy tính. |
| TCL 50DP660 | Menu nhà máy: **Hình ảnh → Nâng cao → Độ sáng**, chọn **Độ tương phản**, gõ **1 9 5 0**, rồi **Other → ADB**. Bật cả Gỡ lỗi USB. Đừng đổi gì khác. |
| Coocaa 酷开 K3 Pro | Tùy chọn nhà phát triển bị ẩn: bật ADB trong menu nhà máy của Coocaa. **Mỗi lần khởi động lại ADB tắt**, phải bật lại. |
| Skyworth 创维 8R40 (K5C) | Công tắc ADB duy nhất: **设置 → 基本设置 → 设备信息 → 更多信息** (Cài đặt → Cơ bản → Thông tin máy → Thêm). **Đừng tắt** `com.tianci.de` hay `com.skyworthdigital.stb.dataprovider`: trang đó lỗi, chỉ khôi phục gốc mới sửa được. |
| Hisense 65D62QH, Vidda MT9653, Skyworth 65A3F | 🔓 TV **không bao giờ hỏi “Cho phép gỡ lỗi USB?”**: mọi thiết bị trong mạng nối được khi ADB bật. Tắt ADB khi xong việc, hoặc để lớp bảo vệ riêng của TV Setup lo. |

> 💡 Nút **Các bước bật ADB** trong app chia từng bước theo hãng. Nguồn các bước TV Trung Quốc: [GenTV](https://github.com/Elaine-Lynn/GenTV) (MIT).

> 💡 Trong **🧭 Bật ADB giúp tôi**, danh sách **Mở Cài đặt qua màn hình chính khác** có **TV Home** đứng đầu. Trang báo “không dùng được” ở box nhà mạng: nhà mạng đã khóa, hỏi tổng đài.
