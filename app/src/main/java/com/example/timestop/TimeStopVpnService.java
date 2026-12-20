package com.example.timestop;

import android.content.Intent;
import android.net.VpnService;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;

/**
 * Bloqueia apenas o tráfego do aplicativo do Roblox.
 * O tráfego entra na interface VPN e é descartado (nunca é encaminhado).
 * Os demais aplicativos continuam com internet normal.
 */
public class TimeStopVpnService extends VpnService {

    public static volatile boolean running = false;
    public static volatile String lastError = null;

    private ParcelFileDescriptor vpnInterface = null;

    private static final String ROBLOX_PACKAGE = "com.roblox.client";

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (vpnInterface != null) {
            return START_STICKY;
        }

        lastError = null;
        Builder builder = new Builder()
                .setSession("ZA WARUDO")
                .addAddress("10.0.0.2", 32)
                .addRoute("0.0.0.0", 0)
                .addDnsServer("8.8.8.8");

        try {
            builder.addAllowedApplication(ROBLOX_PACKAGE);
        } catch (Exception e) {
            lastError = "Roblox não encontrado neste aparelho";
            running = false;
            stopSelf();
            return START_NOT_STICKY;
        }

        try {
            vpnInterface = builder.establish();
            running = vpnInterface != null;
        } catch (Exception e) {
            lastError = "Permissão VPN negada";
            running = false;
        }

        if (!running) {
            stopSelf();
            return START_NOT_STICKY;
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        running = false;
        if (vpnInterface != null) {
            try {
                vpnInterface.close();
            } catch (Exception ignored) {
            }
            vpnInterface = null;
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
