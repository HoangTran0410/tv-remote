# Điều khiển TV bằng Telegram

Nhắn bot của riêng bạn để tắt/bật TV, chỉnh tiếng, mở app, chụp màn hình. Bot chạy trong TV Setup, không mở cổng ra Internet.

1. Trong Telegram, mở **@BotFather**, gửi `/newbot`, đặt tên và username kết thúc bằng `bot`.
2. BotFather trả về một **token** (`123456789:AAH…`). Ai có token là điều khiển được bot: đừng chia sẻ.
3. 🛠️ Cài đặt trên TV hoặc trang web của TV → **Điều khiển bằng Telegram** → **Cho dùng**, dán token, **Lưu**.
4. Bấm **Tạo mã ghép đôi**: mã 6 số hiện trong Cài đặt và trên màn hình TV, dùng một lần, 5 phút.
5. Mở bot (chat riêng, hoặc nhóm: chỉ admin điều khiển), gửi `/pair 123456`. Chat lạ gửi gì bot cũng im lặng.
6. Một chat sai 5 lần: chat đó hết lượt. Tổng sai 30 lần: khoá ghép đôi 15 phút.

Lệnh:

```
/status  /off  /on  /vol 30  /key HOME
/open netflix  /scene Xem phim  /timer 30 (0 = huỷ/cancel)
/say Ăn cơm nhé  /speak Ăn cơm nhé  /shot  /remote  /help
```

**/help** có nút cho việc hay dùng. Lệnh chậm hiện “đang gõ…”; TV im 20 giây hay lỗi thì bot báo.

| Gửi | TV làm gì |
| --- | --- |
| **/say** | Hiện lời nhắn. |
| **/speak** | Hiện và đọc to lời nhắn (TV cần có giọng đọc). |
| 🎤 Tin nhắn thoại | Phát giọng của bạn, kèm một thẻ nhỏ. Từ xa và iPhone đều được, tối đa khoảng 4 phút, cần TV Setup 0.63.2. |
| **/shot** | Gửi ảnh màn hình. YouTube, Netflix và app phim có bản quyền chặn chụp nên ảnh đen, kèm một câu giải thích. |

Chat mới ghép chỉ có quyền **Chỉ remote**; chủ TV nâng lên **Toàn quyền** trong danh sách chat.

Ảnh chụp màn hình đi qua máy chủ Telegram. Dừng bất cứ lúc nào: **Không bật**, **Xoá token** (quên luôn chat) hoặc xoá từng chat.
