# أبو يمن بلاس — Android Native Java

هذه نسخة Android Native مكتوبة بلغة Java وليست موقع WebView. تحتوي على شاشة محادثات، شاشة محادثة، إعدادات، صفحة تواصل مع المطور محمد الحطامي، وزر انتقال إلى واتساب المطور.

## بيانات التواصل المضافة

تمت إضافة واتساب المطور بالرقم `+967784797820` والبريد `wnx101020@gamel.com`. من الإعدادات يمكن فتح محادثة واتساب، أو موقع الدعم، أو تطبيق البريد الإلكتروني.

## بناء APK عبر GitHub Actions

ارفع محتويات هذا المجلد مباشرة إلى جذر مستودع GitHub. ثم افتح **Actions → Build Java Android APK → Run workflow**. بعد النجاح حمّل Artifact باسم `abu-yemen-plus-java-apk`.

## بناء محلي

```bash
./gradlew assembleRelease --no-daemon
```

سيظهر الملف في `app/build/outputs/apk/release/app-release.apk`.

ملاحظة: واجهة المحادثة الحالية Native وتعمل ببيانات تجريبية محلية. ربط تخزين الرسائل والمصادقة الفعلية بقاعدة Supabase يحتاج إضافة طبقة API/SDK لاحقة؛ بيانات Supabase لا تُحفظ داخل Kotlin source.
