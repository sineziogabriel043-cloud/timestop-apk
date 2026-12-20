package com.example.timestop;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.VpnService;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final int REQUEST_VPN = 7;

    private TextView statusLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int pad = 48;

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(pad, pad, pad, pad);
        root.setBackgroundColor(Color.parseColor("#1A102E"));

        TextView title = new TextView(this);
        title.setText("ZA WARUDO");
        title.setTextSize(36f);
        title.setTextColor(Color.parseColor("#FFD76A"));
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText("Parar o tempo do Roblox");
        subtitle.setTextSize(18f);
        subtitle.setTextColor(Color.parseColor("#C9B8FF"));
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        statusLabel = new TextView(this);
        statusLabel.setTextSize(22f);
        statusLabel.setTextColor(Color.WHITE);
        statusLabel.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        statusParams.topMargin = 90;
        root.addView(statusLabel, statusParams);

        Button stopTimeButton = new Button(this);
        stopTimeButton.setText("PARAR O TEMPO");
        stopTimeButton.setTextColor(Color.WHITE);
        stopTimeButton.setBackgroundColor(Color.parseColor("#7B3FE4"));
        LinearLayout.LayoutParams stopParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        stopParams.topMargin = 70;
        stopTimeButton.setOnClickListener(v -> pararTempo());
        root.addView(stopTimeButton, stopParams);

        Button resumeButton = new Button(this);
        resumeButton.setText("VOLTAR O TEMPO");
        resumeButton.setTextColor(Color.parseColor("#22223B"));
        resumeButton.setBackgroundColor(Color.parseColor("#FFD76A"));
        LinearLayout.LayoutParams resumeParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        resumeParams.topMargin = 24;
        resumeButton.setOnClickListener(v -> voltarTempo());
        root.addView(resumeButton, resumeParams);

        setContentView(root);
        atualizarStatus();
    }

    @Override
    protected void onResume() {
        super.onResume();
        atualizarStatus();
    }

    private void pararTempo() {
        Intent prepare = VpnService.prepare(this);
        if (prepare != null) {
            startActivityForResult(prepare, REQUEST_VPN);
            return;
        }
        iniciarServico();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_VPN && resultCode == RESULT_OK) {
            iniciarServico();
        } else if (requestCode == REQUEST_VPN) {
            TimeStopVpnService.lastError = "Permissão VPN negada";
            atualizarStatus();
        }
    }

    private void iniciarServico() {
        startService(new Intent(this, TimeStopVpnService.class));
        atualizarStatus();
    }

    private void voltarTempo() {
        stopService(new Intent(this, TimeStopVpnService.class));
        TimeStopVpnService.lastError = null;
        atualizarStatus();
    }

    private void atualizarStatus() {
        if (TimeStopVpnService.running) {
            statusLabel.setText("⏱ TEMPO PARADO\nRoblox sem internet");
            statusLabel.setTextColor(Color.parseColor("#FF6B6B"));
        } else {
            String erro = TimeStopVpnService.lastError;
            if (erro != null) {
                statusLabel.setText(erro);
                statusLabel.setTextColor(Color.parseColor("#FF6B6B"));
            } else {
                statusLabel.setText("Tempo normal");
                statusLabel.setTextColor(Color.parseColor("#8CE99A"));
            }
        }
    }
}
