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

import com.canopyhost.ModuleReply;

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
          ModuleReply.ok(callId, out.toString());
          break;
        }
        default:
          ModuleReply.err(callId, "module_not_found", "Ping." + method);
      }
    } catch (Throwable t) {
      ModuleReply.err(callId, t);
    }
  }

  private PingModule() {}
}
