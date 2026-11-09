// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A named, one-click permission policy. `Default` mirrors the workstation's
 * provisioned policy (write-class → ask, read-class → allow); `AllowAll` is the
 * live equivalent of `WS_OPENCODE_AUTOAPPROVE` (skip every prompt); `ReadOnly`
 * denies all write-class tools while keeping reads silent. `Custom` is reported
 * (never sent) when the live per-tool policy matches none of the presets.
 */
export const PolicyPreset = {
  Default: "default",
  AllowAll: "allow_all",
  ReadOnly: "read_only",
  Custom: "custom",
} as const;
export type PolicyPreset = (typeof PolicyPreset)[keyof typeof PolicyPreset];

/** Converts `PolicyPreset` values from (`parse`) and to (`serialize`) their JSON form. */
export const PolicyPresetSerializer = {
  parse(json: any, path = "$"): PolicyPreset {
    return decodeString(json, path) as PolicyPreset;
  },

  serialize(value: PolicyPreset | (string & {})): any {
    return value;
  },
};
