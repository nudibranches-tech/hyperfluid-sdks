// this file is @generated
import { decodeString } from "../decode.js";
/** Why a database cannot offer the feature now. */
export const IdentityLoginUnavailableReason = {
  UnsupportedVersion: "unsupported_version",
  UnsupportedEngine: "unsupported_engine",
  KillSwitchOff: "kill_switch_off",
  RuleForbids: "rule_forbids",
  RoleConflict: "role_conflict",
  PreflightFailed: "preflight_failed",
  ClientIdTaken: "client_id_taken",
  UnsupportedDatabaseName: "unsupported_database_name",
  ScopeNotReady: "scope_not_ready",
  SettingNotApplied: "setting_not_applied",
} as const;
export type IdentityLoginUnavailableReason =
  (typeof IdentityLoginUnavailableReason)[keyof typeof IdentityLoginUnavailableReason];

/** Converts `IdentityLoginUnavailableReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityLoginUnavailableReasonSerializer = {
  parse(json: any, path = "$"): IdentityLoginUnavailableReason {
    return decodeString(json, path) as IdentityLoginUnavailableReason;
  },

  serialize(value: IdentityLoginUnavailableReason | (string & {})): any {
    return value;
  },
};
