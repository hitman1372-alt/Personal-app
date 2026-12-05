# Personal SMS App v1.7.2

## تغییرات نسخه 1.7.2
- **رفع باگ همگام‌سازی**: دکمه همگام‌سازی اکنون به درستی صفحه تنظیمات و بخش کلیدها را نمایش می‌دهد
- **تابع syncPage() اضافه شد**: مسیریابی به صفحه sync اصلاح شد
- **versionCode**: 5
- **versionName**: 1.7.2

## ویژگی‌های اصلی
- 📱 اپلیکیشن مدیریت مخارج شخصی به زبان فارسی
- 💬 دریافت خودکار پیامک‌های بانکی و استخراج تراکنش‌ها
- 📋 کارتابل برای پردازش تراکنش‌های در انتظار
- 🔔 اعلان‌های هوشمند برای سررسید اقساط
- ☁️ همگام‌سازی اختیاری با S3
- 💳 مدیریت اقساط و قبوض
- 🏦 تنظیمات پیامک بانکی قابل تنظیم
- 🎯 دسته‌بندی هوشمند با پیشنهاد خودکار

## نصب و استفاده

### روش 1: استفاده از APK آماده (اگر موجود باشد)
1. فایل APK را دانلود کنید
2. نصب را روی گوشی اندروید اجرا کنید
3. مجوزهای RECEIVE_SMS و INTERNET را بپذیرید

### روش 2: ساخت از سورس
**توجه**: به دلیل محدودیت محیط فعلی، Java JDK در دسترس نیست. برای ساخت APK:

1. سورس را روی سیستم ویندوز/لینوکس با Android Studio بارگذاری کنید
2. یا از GitHub Actions استفاده کنید (نیاز به push کردن کد به GitHub)

## GitHub Actions - ساخت خودکار

پروژه شامل workflow خودکار `.github/workflows/build.yml` است که:
- در هر push به شاخه main اجرا می‌شود
- APK با امضای یکسان می‌سازد
- در بخش Artifacts قابل دانلود است

### مراحل آپلود به GitHub:

#### گزینه A: با Git Bash (پیشنهادی)
```bash
# 1. نصب Git از https://git-scm.com/download/win
# 2. راه‌اندازی Git
cd /path/to/sms_app_complete
git init
git add .
git commit -m "Initial commit v1.7.2"

# 3. اتصال به مخزن GitHub
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git branch -M main
git push -u origin main
```

#### گزینه B: با GitHub Desktop
1. دانلود از https://desktop.github.com
2. Create new repository
3. Add existing repository → انتخاب پوشه sms_app_complete
4. Publish repository

#### نکته مهم: آپلود .github folder
پوشه `.github` در رابط وب GitHub قابل آپلود نیست. باید:
- از git CLI استفاده کنید (git add .github && git push)
- یا در GitHub وب، دستی فایل `.github/workflows/build.yml` را ایجاد کنید

## Hot Reload (بارگذاری بدون نصب مجدد)

برای به‌روزرسانی فایل HTML بدون نیاز به نصب مجدد APK:

### روش 1: Android Studio
1. فایل `app/src/main/assets/index.html` را ویرایش کنید
2. Run > Run 'app' (Shift+F10)
3. اپلیکیشن با HTML جدید اجرا می‌شود (بدون نیاز به uninstall)

### روش 2: با Git
```bash
# تغییرات HTML را اعمال کنید
git add app/src/main/assets/index.html
git commit -m "Update HTML to v1.7.3"
git push

# GitHub Actions APK جدید می‌سازد
# دانلود و نصب APK جدید روی همان نسخه قبلی
```

### روش 3: WebView Remote Debugging
1. Enable USB Debugging روی گوشی
2. اتصال به کامپیوتر
3. در Chrome: `chrome://inspect`
4. انتخاب WebView از لیست
5. ویرایش مستقیم HTML/CSS/JS در DevTools

**نکته**: برای hot reload واقعی، باید versionCode را افزایش ندهید، فقط فایل‌های assets را تغییر دهید.

## ساختار پروژه

```
sms_app_complete/
├── app/
│   ├── src/main/
│   │   ├── assets/
│   │   │   ├── index.html          ← فایل اصلی وب‌اپ
│   │   │   └── header.jpg
│   │   ├── java/ir/personal/sms/
│   │   │   ├── MainActivity.java   ← WebView اصلی
│   │   │   ├── SmsReceiver.java    ← دریافت SMS
│   │   │   └── Store.java          ← ذخیره‌سازی
│   │   ├── AndroidManifest.xml
│   │   └── res/
│   ├── build.gradle                ← تنظیمات ساخت
│   └── personal.keystore           ← کلید امضا
├── .github/workflows/build.yml     ← CI/CD
├── build.gradle
├── settings.gradle
└── gradlew
```

## مجوزهای مورد نیاز

- `RECEIVE_SMS`: دریافت پیامک‌های بانکی
- `INTERNET`: همگام‌سازی با S3 (اختیاری)

## پشتیبانی

- Android 7.0 (API 24) به بالا
- Java 17
- Gradle 8.7

## لایسنس

استفاده شخصی
