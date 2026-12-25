package com.aboyemen.plus;

import android.content.Intent;
import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private LinearLayout content;
    private VoiceRecorder voiceRecorder;
    private final int teal = Color.rgb(11, 128, 116);
    private final int ink = Color.rgb(22, 59, 59);
    private final int muted = Color.rgb(117, 137, 135);
    private final int pale = Color.rgb(239, 248, 244);
    private final String developerPhone = "967784797820";
    private final String developerEmail = "wnx101020@gamel.com";
    private final String supportWeb = "https://8328-i23lx7tcbgtd8sudeywoh-e94d2de2.us5.manus.computer/";
    private boolean pendingVideoCall;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        buildShell(); showChats();
    }

    private void buildShell() {
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(Color.rgb(249,252,250)); root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        LinearLayout toolbar = new LinearLayout(this); toolbar.setGravity(Gravity.CENTER_VERTICAL); toolbar.setPadding(dp(20),dp(14),dp(20),dp(14)); toolbar.setBackgroundColor(Color.WHITE);
        TextView brand = label("◉  أبو يمن بلس",20,teal); brand.setTypeface(android.graphics.Typeface.DEFAULT_BOLD); toolbar.addView(brand,new LinearLayout.LayoutParams(0,dp(55),1)); toolbar.addView(actionButton("أ",this::showSettings),new LinearLayout.LayoutParams(dp(46),dp(46))); root.addView(toolbar);
        content = new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL); content.setPadding(dp(16),dp(16),dp(16),dp(10)); ScrollView scroll = new ScrollView(this); scroll.addView(content); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav = new LinearLayout(this); nav.setGravity(Gravity.CENTER); nav.setPadding(dp(8),dp(8),dp(8),dp(8)); nav.setBackgroundColor(Color.WHITE); nav.addView(navButton("المحادثات",this::showChats),new LinearLayout.LayoutParams(0,dp(60),1)); nav.addView(navButton("جهات الاتصال",()->toast("جهات الاتصال ستتوفر بعد ربط قاعدة البيانات")),new LinearLayout.LayoutParams(0,dp(60),1)); nav.addView(navButton("الإعدادات",this::showSettings),new LinearLayout.LayoutParams(0,dp(60),1)); root.addView(nav); setContentView(root);
    }

    private void showChats() { content.removeAllViews(); content.addView(label("مساحتك الخاصة",11,muted)); content.addView(title("المحادثات")); content.addView(searchBox()); content.addView(primaryButton("الحالة",this::showStatus)); content.addView(primaryButton("المجموعات",this::showGroups)); String[][] chats={{"سارة محمد","تمام، أشوفك بعد ساعة إن شاء الله","10:42 ص"},{"محمد القحطاني","أرسلت لك الملف، راجعه لما تفضى","9:18 ص"},{"فريق العمل","ليلى: الاجتماع الساعة 11 صباحًا","أمس"},{"ريم عبدالله","صورة جميلة! من فين التقطتها؟","الأحد"},{"خالد عمر","👍","الاثنين"}}; for(String[] c:chats) content.addView(chatCard(c[0],c[1],c[2])); content.addView(noteCard("خصوصيتك أولًا","رسائلك بينك وبين أصحابك")); }

    private void showSettings() { content.removeAllViews(); content.addView(label("على كيفك",11,muted)); content.addView(title("الإعدادات")); content.addView(sectionLabel("الحساب")); content.addView(settingRow("الخصوصية والأمان","حماية الحساب وآخر ظهور",()->toast("إعدادات الخصوصية جاهزة للربط مع Supabase"))); content.addView(settingRow("بيانات الدخول","البريد، Google ورقم الهاتف",()->toast("تسجيل الدخول عبر Supabase"))); content.addView(sectionLabel("المساعدة والتواصل")); content.addView(settingRow("تواصل مع المطور","محمد الحطامي",this::showDeveloperChat)); content.addView(settingRow("فتح واتساب المطور","انتقل مباشرة إلى محادثة واتساب",this::openDeveloperWhatsApp)); content.addView(settingRow("الدعم عبر الموقع","فتح موقع أبو يمن بلاس",this::openSupportWeb)); content.addView(settingRow("البريد الإلكتروني للدعم",developerEmail,this::openDeveloperEmail)); content.addView(sectionLabel("التطبيق")); content.addView(settingRow("اللغة","العربية",()->toast("العربية مفعّلة"))); content.addView(settingRow("عن أبو يمن بلس","الإصدار 0.1.0",()->toast("أبو يمن بلس — رسائلك، بطريقتك"))); }

    private void showDeveloperChat() { content.removeAllViews(); content.addView(actionButton("‹",this::showSettings),new LinearLayout.LayoutParams(dp(50),dp(45))); content.addView(title("محمد الحطامي")); content.addView(label("المطور • متاح للمساعدة",11,teal)); content.addView(message("مرحبًا، أنا محمد الحطامي مطور أبو يمن بلس. كيف أقدر أساعدك؟",false)); content.addView(message("أهلًا محمد، أحتاج مساعدة في التطبيق.",true)); content.addView(primaryButton("فتح محادثة محمد في واتساب",this::openDeveloperWhatsApp)); content.addView(primaryButton("إرسال بريد إلكتروني للدعم",this::openDeveloperEmail)); content.addView(primaryButton("فتح موقع الدعم",this::openSupportWeb)); }

    private void showConversation(String name,String msg) { content.removeAllViews(); content.addView(actionButton("‹",this::showChats),new LinearLayout.LayoutParams(dp(50),dp(45))); content.addView(title(name)); content.addView(label("متصل الآن",11,teal)); content.addView(primaryButton("مكالمة صوتية",()->startCall(false))); content.addView(primaryButton("مكالمة فيديو",()->startCall(true))); content.addView(message(msg,false)); content.addView(message("وعليكم السلام! تمام الحمد لله.",true)); content.addView(message("أرسل لك التفاصيل بعد قليل.",true)); Button voice=actionButton("اضغط لتسجيل رسالة صوتية",null); voice.setOnClickListener(v->toggleVoice(voice)); content.addView(voice); content.addView(primaryButton("إرسال رسالة",()->toast("سيتم حفظ الرسائل بعد ربط قاعدة البيانات"))); }

    private void showStatus() { content.removeAllViews(); content.addView(actionButton("‹",this::showChats),new LinearLayout.LayoutParams(dp(50),dp(45))); content.addView(title("الحالة")); content.addView(primaryButton("إضافة حالة جديدة",()->toast("سيتم فتح الكاميرا عند إضافة صلاحية الصور"))); content.addView(noteCard("حالتي","لا توجد حالة منشورة الآن")); content.addView(noteCard("سارة محمد","منذ 25 دقيقة • متاحة للمشاهدة")); content.addView(noteCard("فريق العمل","منذ ساعتين • 4 مشاهدات")); }
    private void showGroups() { content.removeAllViews(); content.addView(actionButton("‹",this::showChats),new LinearLayout.LayoutParams(dp(50),dp(45))); content.addView(title("المجموعات")); content.addView(primaryButton("إنشاء مجموعة جديدة",()->toast("سيتم إنشاء المجموعة بعد ربط قاعدة البيانات"))); content.addView(chatCard("فريق العمل","ليلى: الاجتماع الساعة 11 صباحًا","7 رسائل")); content.addView(chatCard("أصدقاء الحارة","محمد: نلتقي بعد المغرب","3 رسائل")); content.addView(chatCard("العائلة","أمي: الله يحفظكم جميعًا","رسالة جديدة")); }

    private void startCall(boolean video) { pendingVideoCall = video; boolean audioMissing = checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED; boolean cameraMissing = video && checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED; if (audioMissing || cameraMissing) { requestPermissions(video ? new String[]{Manifest.permission.RECORD_AUDIO, Manifest.permission.CAMERA} : new String[]{Manifest.permission.RECORD_AUDIO}, 101); } else { openCallActivity(video); } }
    private void openCallActivity(boolean video) { startActivity(new Intent(this, CallActivity.class).putExtra("video", video)); }
    @Override public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) { super.onRequestPermissionsResult(requestCode, permissions, grantResults); if (requestCode != 101) return; for (int result : grantResults) { if (result != PackageManager.PERMISSION_GRANTED) { toast("يلزم السماح بالميكروفون والكاميرا لبدء المكالمة"); return; } } openCallActivity(pendingVideoCall); }
    private void toggleVoice(Button button) { if (voiceRecorder == null) voiceRecorder = new VoiceRecorder(); if (!voiceRecorder.isRecording()) { try { voiceRecorder.start(this); button.setText("إيقاف تسجيل الرسالة الصوتية"); toast("جارٍ التسجيل..."); } catch (Exception e) { toast("تعذر بدء التسجيل"); } } else { voiceRecorder.stop(); button.setText("تم تسجيل الرسالة الصوتية"); toast("تم حفظ الرسالة الصوتية محليًا"); } }

    private void openDeveloperWhatsApp(){ startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/"+developerPhone))); }
    private void openDeveloperEmail(){ Intent i=new Intent(Intent.ACTION_SENDTO,Uri.parse("mailto:"+developerEmail)); i.putExtra(Intent.EXTRA_SUBJECT,"دعم أبو يمن بلاس"); startActivity(Intent.createChooser(i,"اختر تطبيق البريد")); }
    private void openSupportWeb(){ startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(supportWeb))); }

    private View chatCard(String name,String msg,String time){ LinearLayout row=new LinearLayout(this); row.setGravity(Gravity.CENTER_VERTICAL); row.setPadding(dp(13),dp(12),dp(13),dp(12)); row.setBackgroundColor(Color.WHITE); row.setOnClickListener(v->showConversation(name,msg)); TextView avatar=label(name.substring(0,1),17,Color.WHITE); avatar.setGravity(Gravity.CENTER); avatar.setBackgroundColor(teal); row.addView(avatar,new LinearLayout.LayoutParams(dp(48),dp(48))); LinearLayout copy=new LinearLayout(this); copy.setOrientation(LinearLayout.VERTICAL); copy.setPadding(dp(12),0,dp(12),0); copy.addView(label(name,14,ink)); copy.addView(label(msg,11,muted)); row.addView(copy,new LinearLayout.LayoutParams(0,-2,1)); row.addView(label(time,10,muted)); LinearLayout wrap=new LinearLayout(this); wrap.setPadding(0,0,0,dp(8)); wrap.addView(row); return wrap; }
    private View settingRow(String name,String detail,final Runnable action){ LinearLayout row=new LinearLayout(this); row.setOrientation(LinearLayout.VERTICAL); row.setPadding(dp(16),dp(14),dp(16),dp(14)); row.setBackgroundColor(Color.WHITE); row.setOnClickListener(v->action.run()); row.addView(label(name,14,ink)); row.addView(label(detail,11,muted)); return row; }
    private View message(String text,boolean mine){ TextView bubble=label(text,13,mine?teal:ink); bubble.setPadding(dp(15),dp(12),dp(15),dp(12)); bubble.setBackgroundColor(mine?Color.rgb(222,242,234):Color.WHITE); LinearLayout wrap=new LinearLayout(this); wrap.setGravity(mine?Gravity.START:Gravity.END); wrap.setPadding(0,dp(7),0,dp(7)); wrap.addView(bubble); return wrap; }
    private View noteCard(String a,String b){ LinearLayout c=new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(dp(16),dp(15),dp(16),dp(15)); c.setBackgroundColor(pale); c.addView(label(a,13,teal)); c.addView(label(b,10,muted)); return c; }
    private View searchBox(){ TextView t=label("⌕   ابحث في محادثاتك",12,muted); t.setPadding(dp(16),dp(14),dp(16),dp(14)); t.setBackgroundColor(Color.WHITE); return t; }
    private TextView sectionLabel(String t){ TextView v=label(t,11,muted); v.setPadding(0,dp(20),0,dp(8)); return v; }
    private TextView title(String t){ TextView v=label(t,26,ink); v.setTypeface(android.graphics.Typeface.DEFAULT_BOLD); v.setPadding(0,dp(4),0,dp(14)); return v; }
    private TextView label(String t,float s,int c){ TextView v=new TextView(this); v.setText(t); v.setTextSize(s); v.setTextColor(c); v.setTextDirection(View.TEXT_DIRECTION_ANY); return v; }
    private Button actionButton(String t,final Runnable r){ Button b=new Button(this); b.setText(t); b.setTextColor(teal); if (r != null) b.setOnClickListener(v->r.run()); return b; }
    private Button primaryButton(String t,final Runnable r){ Button b=actionButton(t,r); b.setTextColor(Color.WHITE); b.setBackgroundColor(teal); b.setLayoutParams(new LinearLayout.LayoutParams(-1,dp(52))); return b; }
    private Button navButton(String t,final Runnable r){ Button b=actionButton(t,r); b.setTextSize(11); return b; }
    private void toast(String t){ Toast.makeText(this,t,Toast.LENGTH_LONG).show(); }
    private int dp(int v){ return (int)(v*getResources().getDisplayMetrics().density); }
}