package com.keebocs.borderfuel;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
 super.onCreate(state);
 WebView web = new WebView(this);
 if(android.os.Build.VERSION.SDK_INT >= 35) {
 web.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets s=i.getInsets(android.view.WindowInsets.Type.systemBars() | android.view.WindowInsets.Type.ime());v.setPadding(s.left,s.top,s.right,s.bottom);return i;});
 }
 web.getSettings().setJavaScriptEnabled(true);
 web.getSettings().setDomStorageEnabled(true);
 web.getSettings().setAllowFileAccess(false);
 setContentView(web);
 web.loadUrl("file:///android_asset/index.html");
 }
}
