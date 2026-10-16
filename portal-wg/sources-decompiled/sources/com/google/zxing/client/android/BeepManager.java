package com.google.zxing.client.android;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import androidx.core.text.TextDirectionHeuristicsCompat;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.portal.wg.lite.R;
import java.io.IOException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BeepManager {
    public boolean beepEnabled;
    public final Object context;

    public /* synthetic */ BeepManager(Object obj, boolean z) {
        this.context = obj;
        this.beepEnabled = z;
    }

    public boolean defaultIsRtl() {
        return this.beepEnabled;
    }

    public boolean isRtl(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            TextDirectionHeuristicsCompat.FirstStrong firstStrong = (TextDirectionHeuristicsCompat.FirstStrong) this.context;
            if (firstStrong == null) {
                return defaultIsRtl();
            }
            firstStrong.getClass();
            char c = 2;
            for (int i2 = 0; i2 < i && c == 2; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                BeepManager beepManager = TextDirectionHeuristicsCompat.LTR;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                c = 2;
                                break;
                        }
                    }
                    c = 0;
                }
                c = 1;
            }
            if (c == 0) {
                return true;
            }
            if (c == 1) {
                return false;
            }
            return defaultIsRtl();
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, android.media.MediaPlayer$OnCompletionListener] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.media.MediaPlayer$OnErrorListener, java.lang.Object] */
    public void playBeepSound() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
        mediaPlayer.setOnCompletionListener(new Object());
        mediaPlayer.setOnErrorListener(new Object());
        try {
            AssetFileDescriptor openRawResourceFd = ((Context) this.context).getResources().openRawResourceFd(R.raw.zxing_beep);
            try {
                mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                openRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Throwable th) {
                openRawResourceFd.close();
                throw th;
            }
        } catch (IOException e) {
            Log.w("BeepManager", e);
            mediaPlayer.reset();
            mediaPlayer.release();
        }
    }

    public BeepManager(CaptureActivity captureActivity) {
        this.beepEnabled = true;
        captureActivity.setVolumeControlStream(3);
        this.context = captureActivity.getApplicationContext();
    }

    public BeepManager(TextDirectionHeuristicsCompat.FirstStrong firstStrong, boolean z) {
        this.context = firstStrong;
        this.beepEnabled = z;
    }
}
