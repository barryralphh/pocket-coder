package dev.pocket.coder;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.io.InputStream;
import java.util.Scanner;

public class MainActivity extends Activity {
  @Override
  protected void onCreate(Bundle state) {
    super.onCreate(state);
    WebView web = new WebView(this);
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.setWebChromeClient(new WebChromeClient());
    web.setFitsSystemWindows(true);
    setContentView(web);
    try (InputStream in = getAssets().open("index.html"); Scanner s = new Scanner(in, "UTF-8")) {
      web.loadDataWithBaseURL("https://pocket.local/", s.useDelimiter("\\A").next(), "text/html", "utf-8", null);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
