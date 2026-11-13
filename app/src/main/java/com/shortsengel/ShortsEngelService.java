package com.shortsengel;

import android.accessibilityservice.AccessibilityService;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

public class ShortsEngelService extends AccessibilityService {

    private static final String YT = "com.google.android.youtube";

    // YouTube'un Shorts oynatıcısına ait ekran öğeleri
    private static final String[] SHORTS_IDS = {
        YT + ":id/reel_recycler",
        YT + ":id/reel_player_page_container",
        YT + ":id/reel_watch_player"
    };

    private long sonGeri = 0;

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) return;
        if (!YT.equals(String.valueOf(event.getPackageName()))) return;

        long simdi = SystemClock.uptimeMillis();
        if (simdi - sonGeri < 400) return; // art arda basmayı önler

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return;
        if (!YT.equals(String.valueOf(root.getPackageName()))) return;

        for (String id : SHORTS_IDS) {
            List<AccessibilityNodeInfo> bulunan = root.findAccessibilityNodeInfosByViewId(id);
            if (bulunan == null) continue;
            for (AccessibilityNodeInfo n : bulunan) {
                if (n != null && n.isVisibleToUser()) {
                    sonGeri = simdi;
                    performGlobalAction(GLOBAL_ACTION_BACK);
                    return;
                }
            }
        }
    }

    @Override
    public void onInterrupt() { }
}
