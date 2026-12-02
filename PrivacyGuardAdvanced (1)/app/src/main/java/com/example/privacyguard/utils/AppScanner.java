
package com.example.privacyguard.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.List;

public class AppScanner {
    public static List<PackageInfo> getApps(Context context){
        PackageManager pm = context.getPackageManager();
        return pm.getInstalledPackages(0);
    }
}
