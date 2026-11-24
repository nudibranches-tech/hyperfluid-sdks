// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ConfigAppliedState,
  ConfigAppliedStateSerializer,
} from "./configAppliedState.js";

export interface ConfigAppliedView {
  /** The operator's message, in its own words. */
  message?: string | null | undefined;
  /**
   * The operator's reason code (`CapabilityMissing`, `VersioningNotOpen`,
   * `InvalidConfig`, `UnknownStorageClass`, `ObjectLockNotOpen`,
   * `ObjectLockNotEnabledAtCreation`, `<Kind>NotApplied`, `QuotaNotApplied`,
   * `BackendNotReady`...). Absent when nothing names one.
   */
  reason?: string | null | undefined;
  state: ConfigAppliedState | (string & {});
}

/** Converts `ConfigAppliedView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfigAppliedViewSerializer = {
  parse(json: any, path = "$"): ConfigAppliedView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "reason", "state"]),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      state: ConfigAppliedStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ConfigAppliedView): any {
    return {
      ...extraProperties(value, ["message", "reason", "state"]),
      message: value.message,
      reason: value.reason,
      state: ConfigAppliedStateSerializer.serialize(value.state),
    };
  },
};
