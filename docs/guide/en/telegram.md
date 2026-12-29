# Control the TV from Telegram

Message your own bot to turn the TV off or on, set the volume, open apps, take a screenshot. The bot runs in TV Setup and opens no port to the Internet.

1. In Telegram open **@BotFather**, send `/newbot`, pick a name and a username ending in `bot`.
2. BotFather returns a **token** (`123456789:AAH…`). Whoever has it controls the bot: share it with no one.
3. 🛠️ Settings on the TV or its web page → **Control by Telegram** → **On**, paste the token, **Save**.
4. Press **Make pairing code**: a 6-digit code shows in Settings and on the TV screen, single use, 5 minutes.
5. Open the bot (private chat, or a group: admins only), send `/pair 123456`. Unknown chats get no answer at all.
6. 5 wrong in one chat: that chat is out. 30 in all: pairing locks 15 min.

Commands:

```
/status  /off  /on  /vol 30  /key HOME
/open netflix  /scene Xem phim  /timer 30 (0 = huỷ/cancel)
/say Ăn cơm nhé  /speak Ăn cơm nhé  /shot  /remote  /help
```

**/help** has buttons for everyday things. Slow commands show “typing…”; a TV silent for 20 s or a failure is told.

| Send | What the TV does |
| --- | --- |
| **/say** | Shows the message. |
| **/speak** | Shows it and reads it aloud (the TV needs a voice engine). |
| 🎤 A voice message | Plays your own voice, with a small card. From anywhere, an iPhone too; up to about 4 minutes, needs TV Setup 0.63.2. |
| **/shot** | Sends a screenshot. YouTube, Netflix and other apps with protected video block it: the picture is black, with a line saying why. |

A new chat gets **Remote only** rights; the owner can raise it to **Full access** in the chat list.

Screenshots pass through Telegram's servers. Stop any time: **Off**, **Remove token** (forgets chats too) or remove one chat.
