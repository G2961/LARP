package com.portal.wg.lite.util;

import android.util.Base64;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class WarpGenerator {
    public static final List MIRRORS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://vless-portal.netlify.app", "https://portal-warp.netlify.app", "https://warp-vless.netlify.app", "https://portal-vless.netlify.app", "https://warp-porta.netlify.app", "https://warpgen.netlify.app", "https://portawg11.netlify.app", "https://warp-vless1.netlify.app", "https://strugov.netlify.app", "https://portawg1.netlify.app", "https://portalwg.netlify.app", "https://warp-gen1.vercel.app", "https://vip-str.vercel.app", "https://vless-warp.vercel.app", "https://wgportal.vercel.app", "https://warp1-eta.vercel.app", "https://warp-ge.vercel.app", "https://str-vip.vercel.app", "https://warp-vless.vercel.app", "https://vipwarp.vercel.app", "https://warp-g.vercel.app", "https://port-vip.vercel.app", "https://warp-vless22.vercel.app", "https://warp-vless11.vercel.app", "https://warp-vless55.vercel.app", "https://warp-gen11.vercel.app", "https://warp-vless77.vercel.app", "https://warp-vless66.vercel.app", "https://warp-vless44.vercel.app", "https://warp-vless33.vercel.app", "https://warp-vless12.vercel.app", "https://portal-nexus-opal.vercel.app", "https://portal-matrix.vercel.app", "https://portal-flux-rose.vercel.app", "https://shadowportal.vercel.app", "https://portal-infinity.vercel.app", "https://portal-reactor.vercel.app", "https://darknet-portal-seven.vercel.app", "https://portal-pulse-theta.vercel.app", "https://cyberportal-x.vercel.app", "https://cyberportal-core.vercel.app", "https://cyberlink-two.vercel.app", "https://wgconnect.vercel.app", "https://kiberport.vercel.app", "https://cyber-portal-ten.vercel.app", "https://kiberportal.vercel.app", "https://hyperportal-sable.vercel.app", "https://neuroportal.vercel.app", "https://portalcyber.vercel.app", "https://cybportal.vercel.app", "https://wg-gate.vercel.app", "https://shadowportal.netlify.app", "https://portal-flux.netlify.app", "https://ghostportal.netlify.app", "https://portal-void.netlify.app", "https://portal-matrix.netlify.app", "https://neonportal.netlify.app", "https://bypass-portal.netlify.app", "https://portal-nexus.netlify.app", "https://cyberportal-core.netlify.app", "https://dapper-brioche-3cb6bb.netlify.app", "https://portal-infinity.netlify.app", "https://portal-reactor.netlify.app", "https://warp.cyberportal.workers.dev", "https://kiber.cyberportal.workers.dev", "https://vless.cyberportal.workers.dev", "https://super.cyberportal.workers.dev", "https://zet.cyberportal.workers.dev", "https://vip-portal.cyberportal.workers.dev", "https://xxx.cyberportal.workers.dev", "https://test.cyberportal.workers.dev", "https://zero.cyberportal.workers.dev", "https://pro.cyberportal.workers.dev", "https://vip-port.cyberportal.workers.dev", "https://github.cyberportal.workers.dev", "https://vip.cyberportal.workers.dev", "https://portal.cyberportal.workers.dev", "https://str.cyberportal.workers.dev", "https://warp-vless.cyberportal.workers.dev", "https://git.cyberportal.workers.dev"});

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class GenerationResult {
        public final String config;
        public final String errorMessage;
        public final String mirrorUsed;
        public final boolean success;

        public GenerationResult(boolean z, String str, String str2, String str3, int i) {
            str = (i & 2) != 0 ? null : str;
            str2 = (i & 4) != 0 ? null : str2;
            str3 = (i & 8) != 0 ? null : str3;
            this.success = z;
            this.config = str;
            this.errorMessage = str2;
            this.mirrorUsed = str3;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof GenerationResult) {
                    GenerationResult generationResult = (GenerationResult) obj;
                    if (this.success != generationResult.success || !Intrinsics.areEqual(this.config, generationResult.config) || !Intrinsics.areEqual(this.errorMessage, generationResult.errorMessage) || !Intrinsics.areEqual(this.mirrorUsed, generationResult.mirrorUsed)) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3 = Boolean.hashCode(this.success) * 31;
            int i = 0;
            String str = this.config;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i2 = (hashCode3 + hashCode) * 31;
            String str2 = this.errorMessage;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i3 = (i2 + hashCode2) * 31;
            String str3 = this.mirrorUsed;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return i3 + i;
        }

        public final String toString() {
            return "GenerationResult(success=" + this.success + ", config=" + this.config + ", errorMessage=" + this.errorMessage + ", mirrorUsed=" + this.mirrorUsed + ")";
        }
    }

    public static final GenerationResult access$tryGenerateFromMirror(String str) {
        String str2;
        URLConnection openConnection = new URL(Fragment$$ExternalSyntheticOutline0.m(str, "/api/warp")).openConnection();
        Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        try {
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setRequestProperty("User-Agent", "PortalWG-Android/2.0");
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setDoOutput(true);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("selectedServices", new JSONArray());
                jSONObject.put("siteMode", "all");
                jSONObject.put("deviceType", "phone");
                jSONObject.put("selectedDns", "xbox-dns.ru");
                jSONObject.put("warpMode", "cloudflare");
                jSONObject.put("amneziaMode", "default");
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                try {
                    outputStreamWriter.write(jSONObject.toString());
                    outputStreamWriter.flush();
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        GenerationResult generationResult = new GenerationResult(false, null, "HTTP " + responseCode + " from " + str, null, 10);
                        httpURLConnection.disconnect();
                        return generationResult;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        String readText = ResultKt.readText(bufferedReader);
                        bufferedReader.close();
                        JSONObject jSONObject2 = new JSONObject(readText);
                        if (jSONObject2.optBoolean("success", false)) {
                            JSONObject optJSONObject = jSONObject2.optJSONObject("content");
                            if (optJSONObject != null) {
                                str2 = optJSONObject.optString("configBase64");
                            } else {
                                str2 = null;
                            }
                            if (str2 != null) {
                                byte[] decode = Base64.decode(str2, 0);
                                Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
                                GenerationResult generationResult2 = new GenerationResult(true, new String(decode, Charsets.UTF_8), null, str, 4);
                                httpURLConnection.disconnect();
                                return generationResult2;
                            }
                        }
                        GenerationResult generationResult3 = new GenerationResult(false, null, jSONObject2.optString("message", "Unknown error"), null, 10);
                        httpURLConnection.disconnect();
                        return generationResult3;
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "Connection error";
                }
                GenerationResult generationResult4 = new GenerationResult(false, null, message, null, 10);
                httpURLConnection.disconnect();
                return generationResult4;
            }
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
    }
}
