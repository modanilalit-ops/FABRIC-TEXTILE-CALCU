package com.sarika.fabriccosting;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Matches window.Android.shareToWhatsApp(message) used by the HTML
        this.bridge.getWebView().addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void shareToWhatsApp(String message) {
                Intent send = new Intent(Intent.ACTION_SEND);
                send.setType("text/plain");
                send.putExtra(Intent.EXTRA_TEXT, message);
                send.setPackage("com.whatsapp");
                try {
                    startActivity(send);
                } catch (ActivityNotFoundException e) {
                    send.setPackage(null);
                    Intent chooser = Intent.createChooser(send, "Share");
                    chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(chooser);
                }
            }
        }, "Android");
    }
}
