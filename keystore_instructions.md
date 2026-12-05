# دستورالعمل ساخت Keystore

برای حل مشکل "App not installed" و امضای یکسان APK، باید یک keystore ثابت ایجاد کنید.

## روش 1: ساخت در سیستم محلی (توصیه می‌شود)

```bash
keytool -genkeypair -v \
  -keystore personal.keystore \
  -alias personal \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -storepass personal123 \
  -keypass personal123 \
  -dname "CN=Personal, OU=Personal, O=Personal, L=Tehran, ST=Tehran, C=IR"
```

سپس فایل `personal.keystore` را در مسیر `app/personal.keystore` قرار دهید.

## روش 2: ساخت در GitHub Actions

فایل `.github/workflows/build.yml` را بروزرسانی کنید تا keystore را خودکار بسازد:

```yaml
- name: Create keystore
  run: |
    keytool -genkeypair -v \
      -keystore app/personal.keystore \
      -alias personal \
      -keyalg RSA \
      -keysize 2048 \
      -validity 10000 \
      -storepass personal123 \
      -keypass personal123 \
      -dname "CN=Personal, OU=Personal, O=Personal, L=Tehran, ST=Tehran, C=IR"
```

## روش 3: استفاده از keystore موجود

اگر قبلاً APK را build کرده‌اید، keystore در مسیر زیر است:
- Linux/Mac: `~/.android/debug.keystore`
- Windows: `%USERPROFILE%\.android\debug.keystore`

آن را کپی کرده و به عنوان `app/personal.keystore` استفاده کنید، سپس در `build.gradle` رمزها را تغییر دهید:
- storePassword: `android`
- keyPassword: `android`
- keyAlias: `androiddebugkey`

## نکات مهم

1. **حذف نصب قبلی**: قبل از نصب APK جدید، حتماً نسخه قبلی را uninstall کنید
2. **همگام‌سازی داده**: بعد از نصب مجدد، کلیدهای S3 را در منوی همگام‌سازی وارد کنید
3. **امضای یکسان**: همیشه از همان keystore استفاده کنید تا مشکل "App not installed" پیش نیاید

## اطلاعات فعلی build.gradle

```gradle
storeFile file('personal.keystore')
storePassword 'personal123'
keyAlias 'personal'
keyPassword 'personal123'
```
