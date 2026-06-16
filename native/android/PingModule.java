// PingModule.java — the Android native impl for the `canopy/ping` demo capability.
//
// This file lives IN THE PACKAGE (canopy/ping/native/android/), not in the host app — the
// canopy-native autolinker folds it into the build via a generated Gradle source-set entry, and
// generates the `registerModule("Ping")` call. The host (canopy/native) is never edited.
//
// The C1 ABI routes __canopy_call("Ping", method, argsJson, callId) to this static invoke()
// (resolved reflectively by name: com.canopyhost.modules.PingModule). Wire contract (Ping.can):
//   echo {"message": <string>} -> {"reply": <string>}
package com.canopyhost.modules;

import com.canopyhost.CanopyHostJni;

import org.json.JSONObject;

public final class PingModule {

  public static void invoke(String method, String argsJson, String callId) {
    try {
      JSONObject args = new JSONObject(argsJson == null || argsJson.isEmpty() ? "{}" : argsJson);
      switch (method) {
        case "echo": {
          String msg = args.optString("message", "");
          JSONObject out = new JSONObject();
          out.put("reply", "pong: " + msg);
          resolve(callId, out.toString());
          break;
        }
        default:
          reject(callId, "module_not_found", "Ping." + method);
      }
    } catch (Throwable t) {
      reject(callId, "rejected", t.getClass().getSimpleName()
          + (t.getMessage() != null ? ": " + t.getMessage() : ""));
    }
  }

  private static void resolve(String callId, String resultJson) {
    CanopyHostJni.resolveModule(callId, "", resultJson);
  }

  private static void reject(String callId, String code, String message) {
    try {
      JSONObject err = new JSONObject();
      err.put("code", code);
      err.put("message", message == null ? "" : message);
      CanopyHostJni.resolveModule(callId, err.toString(), "");
    } catch (Exception e) {
      CanopyHostJni.resolveModule(callId, "{\"code\":\"rejected\"}", "");
    }
  }

  private PingModule() {}
}
