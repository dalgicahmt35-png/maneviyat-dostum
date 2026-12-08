package com.maneviyat.dostum;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private final int green = Color.rgb(3, 58, 39);
    private final int gold = Color.rgb(222, 180, 83);
    private TextToSpeech tts;
    private boolean ttsReady = false;
    private LinearLayout root;
    private static final int VOICE_REQUEST = 71;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(green);
        getWindow().setNavigationBarColor(Color.rgb(0, 35, 25));
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(new Locale("tr", "TR"));
                ttsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED;
            }
        });
        showHome();
    }

    private GradientDrawable shape(int color, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(28);
        if (stroke != 0) d.setStroke(2, stroke);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void showHome() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 16, 18, 20); root.setBackgroundColor(green);
        scroll.addView(root);
        setContentView(scroll);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = text("☾  Maneviyat Dostum", 27, gold, true);
        header.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        TextView settings = text("⚙", 28, gold, true); header.addView(settings);
        root.addView(header);
        TextView subtitle = text("Hayırlı günler, Ahmet kardeşim", 15, Color.WHITE, false);
        subtitle.setPadding(4, 6, 4, 16); root.addView(subtitle);

        TextView hero = text("🕋\n\nKÂBE’YE GÖNÜL VERENLERE\nHuzur ve bereket olsun", 23, Color.WHITE, true);
        hero.setGravity(Gravity.CENTER); hero.setPadding(12, 38, 12, 38);
        hero.setBackground(shape(Color.rgb(18, 83, 57), gold));
        root.addView(hero, margin(-1, 205, 0, 12, 0, 14));

        TextView prayer = text("NAMAZ VAKİTLERİ\n\nİmsak      Güneş      Öğle      İkindi      Akşam      Yatsı\n--:--       --:--       --:--      --:--       --:--       --:--\n\nKonum izni verildiğinde vakitler hesaplanacak.", 15, green, true);
        prayer.setGravity(Gravity.CENTER); prayer.setPadding(12, 18, 12, 18);
        prayer.setBackground(shape(Color.rgb(250, 241, 216), gold));
        root.addView(prayer, margin(-1, -2, 0, 0, 0, 14));

        LinearLayout row1 = new LinearLayout(this); row1.setOrientation(LinearLayout.HORIZONTAL);
        row1.addView(card("🧭  Kıble Pusulası", "Kâbe yönünü bul"), new LinearLayout.LayoutParams(0, 112, 1));
        row1.addView(card("📖  Kur’an ve Hatim", "Dinle, oku, takip et"), new LinearLayout.LayoutParams(0, 112, 1));
        root.addView(row1);
        LinearLayout row2 = new LinearLayout(this); row2.setOrientation(LinearLayout.HORIZONTAL);
        row2.addView(card("🗓  Dinî Takvim", "Kandiller ve özel günler"), new LinearLayout.LayoutParams(0, 112, 1));
        row2.addView(card("🔭  Bilim ve İslam", "Tartışmalar ve dinletiler"), new LinearLayout.LayoutParams(0, 112, 1));
        root.addView(row2);

        TextView assistant = text("🎙  Sesli Asistan\nAhmet kardeşim, benimle konuş", 19, Color.WHITE, true);
        assistant.setGravity(Gravity.CENTER); assistant.setPadding(12, 22, 12, 22);
        assistant.setBackground(shape(Color.rgb(8, 40, 68), gold));
        assistant.setOnClickListener(v -> startVoice());
        root.addView(assistant, margin(-1, -2, 0, 14, 0, 14));

        TextView note = text("Ana Sayfa     •     Namaz     •     Hatim     •     Dinletiler     •     Menü", 13, gold, true);
        note.setGravity(Gravity.CENTER); root.addView(note);
        TextView disclaimer = text("İlk sürüm arayüz prototipidir. Canlı namaz vakitleri, pusula, Kur’an yayınları ve sohbet servisi sonraki geliştirme adımlarıdır.", 12, Color.LTGRAY, false);
        disclaimer.setPadding(4, 18, 4, 4); root.addView(disclaimer);
    }

    private LinearLayout.LayoutParams margin(int w, int h, int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h);
        p.setMargins(l,t,r,b); return p;
    }

    private View card(String title, String desc) {
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER); box.setPadding(8, 8, 8, 8);
        box.setBackground(shape(Color.rgb(9, 76, 51), gold));
        TextView a = text(title, 16, gold, true); a.setGravity(Gravity.CENTER);
        TextView b = text(desc, 12, Color.WHITE, false); b.setGravity(Gravity.CENTER);
        box.addView(a); box.addView(b);
        LinearLayout.LayoutParams p = (LinearLayout.LayoutParams) box.getLayoutParams();
        box.setOnClickListener(v -> Toast.makeText(this, title + " bölümü sonraki geliştirme aşamasında.", Toast.LENGTH_SHORT).show());
        box.setPadding(6, 8, 6, 8);
        return box;
    }

    private void startVoice() {
        if (ttsReady) tts.speak("Ahmet kardeşim, selamün aleyküm. Hoş geldin. Sana nasıl yardımcı olabilirim?", TextToSpeech.QUEUE_FLUSH, null, "welcome");
        try {
            Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "tr-TR");
            i.putExtra(RecognizerIntent.EXTRA_PROMPT, "Seni dinliyorum Ahmet kardeşim");
            startActivityForResult(i, VOICE_REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, "Bu telefonda ses tanıma hizmeti bulunamadı.", Toast.LENGTH_LONG).show();
        }
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == VOICE_REQUEST && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) {
                String heard = results.get(0);
                Toast.makeText(this, "Duyduğum: " + heard, Toast.LENGTH_LONG).show();
                if (ttsReady) tts.speak("Seni duydum Ahmet kardeşim. Bu ilk sürümde çevrimiçi sohbet bağlantısı henüz eklenmedi.", TextToSpeech.QUEUE_FLUSH, null, "heard");
            }
        }
    }

    @Override protected void onDestroy() {
        if (tts != null) { tts.stop(); tts.shutdown(); }
        super.onDestroy();
    }
}
