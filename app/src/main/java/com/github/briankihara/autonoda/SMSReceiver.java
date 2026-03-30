package com.github.briankihara.autonoda;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsMessage;

public class SMSReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            Object[] pdus = (Object[]) bundle.get("pdus");
            if (pdus != null) {
                for (Object pdu : pdus) {
                    SmsMessage smsMessage = SmsMessage.createFromPdu((byte[]) pdu);
                    String messageBody = smsMessage.getMessageBody();

                    // Check for the trigger word "START"
                    if (messageBody != null && messageBody.equalsIgnoreCase("Start")) {
                        // Start the USSD session
                        String ussdCode = "*" + "544" + Uri.encode("#");
                        Intent dialIntent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + ussdCode));
                        dialIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(dialIntent);
                    }
                }
            }
        }
    }
}
