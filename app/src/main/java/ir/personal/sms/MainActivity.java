package ir.personal.sms;
import android.Manifest;
import android.app.Activity;
import android.content.*;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import java.io.*;

public class MainActivity extends Activity {
  WebView w;
  static final String HTML_URL="https://raw.githubusercontent.com/YOUR_USERNAME/YOUR_REPO/main/personal_v1.7.1.html";
  
  public void onCreate(Bundle b){
    super.onCreate(b);
    requestPermissions(new String[]{Manifest.permission.RECEIVE_SMS,Manifest.permission.READ_SMS,Manifest.permission.POST_NOTIFICATIONS},1);
    w=new WebView(this);
    WebSettings s=w.getSettings();
    s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);s.setCacheMode(WebSettings.LOAD_DEFAULT);
    w.setWebViewClient(new WebViewClient(){
      public void onReceivedError(WebView v,WebResourceRequest r,WebResourceError e){
        if(r.getUrl().toString().equals(HTML_URL))w.loadUrl("file:///android_asset/index.html");
      }
    });
    w.addJavascriptInterface(new Br(),"Android");
    setContentView(w);
    try{w.loadUrl(HTML_URL);}catch(Exception e){w.loadUrl("file:///android_asset/index.html");}
  }
  protected void onNewIntent(Intent i){super.onNewIntent(i);w.evaluateJavascript("smsCheck()",null);}
  public void onBackPressed(){moveTaskToBack(true);}
  class Br {
    @JavascriptInterface public String pending(){return Store.sp(MainActivity.this).getString("pending","[]");}
    @JavascriptInterface public void done(String id){Store.done(MainActivity.this,id);}
    @JavascriptInterface public String senders(){return Store.senders(MainActivity.this);}
    @JavascriptInterface public void setSenders(String v){Store.sp(MainActivity.this).edit().putString("senders",v).apply();}
    @JavascriptInterface public String getS3Keys(){return Store.sp(MainActivity.this).getString("s3keys","[]");}
    @JavascriptInterface public void saveS3Keys(String accessKey,String secretKey){
      Store.sp(MainActivity.this).edit().putString("s3keys","[\""+accessKey+"\",\""+secretKey+"\"]").apply();
    }
    @JavascriptInterface public int scan(){
      int n=0;
      try(Cursor c=getContentResolver().query(Uri.parse("content://sms/inbox"),new String[]{"address","body","date"},null,null,"date DESC LIMIT 300")){
        while(c!=null&&c.moveToNext()){
          if(Store.match(MainActivity.this,c.getString(0))&&Store.add(MainActivity.this,c.getString(1),c.getLong(2)))n++;
        }
      }catch(Exception e){}
      return n;
    }
  }
}
