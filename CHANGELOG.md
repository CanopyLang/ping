# Changelog — canopy/ping

## Unreleased (1.0.x)

- `PingModule.java` completes every call through the host runtime's `com.canopyhost.ModuleReply`
  (`ok` / `err`), like every other capability module (CONSOLIDATION W2-3).
- Device-free wire-contract tests in `tests/Test/Ping.can` on `Native.Testing.Host`
  (`canopy test tests/`); `canopy/native` 0.2.0+ (for the test host) and `canopy/test` 3.x.
