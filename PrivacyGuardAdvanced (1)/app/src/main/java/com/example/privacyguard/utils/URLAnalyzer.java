
package com.example.privacyguard.utils;

public class URLAnalyzer {

    public static boolean isPhishing(String url) {
        return url.contains("@") || url.length() > 50;
    }
}
