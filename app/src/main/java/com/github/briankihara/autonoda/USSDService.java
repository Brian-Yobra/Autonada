package com.github.briankihara.autonoda;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.os.Bundle;
import java.util.List;

public class USSDService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        AccessibilityNodeInfo nodeInfo = event.getSource();
        if (nodeInfo == null) return;

        // 1. Look for the USSD Dialog input field
        List<AccessibilityNodeInfo> inputs = nodeInfo.findAccessibilityNodeInfosByViewId("com.android.phone:id/input_field");

        if (!inputs.isEmpty()) {
            AccessibilityNodeInfo editText = inputs.get(0);

            // 2. Logic to decide what to send based on screen text
            String screenText = nodeInfo.toString();
            String inputToSend = "";

            if (screenText.contains("GEN")) {
                inputToSend = "0"; // Step 1
           } //else if (screenText.contains("Confirm Purchase")) {
//                inputToSend = "2"; // Step 2
//            }

            // 3. Perform the input and click 'Send'
            Bundle arguments = new Bundle();
            arguments.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, inputToSend);
            editText.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, arguments);

            List<AccessibilityNodeInfo> buttons = nodeInfo.findAccessibilityNodeInfosByText("Send");
            for (AccessibilityNodeInfo button : buttons) {
                button.performAction(AccessibilityNodeInfo.ACTION_CLICK);
            }
        }
    }

    @Override public void onInterrupt() {}
}
