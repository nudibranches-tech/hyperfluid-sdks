// this file is @generated
import { decodeString } from "../decode.js";

export const ConnectionPreset = {
  Google: "Google",
  Microsoft: "Microsoft",
  Apple: "Apple",
  GitHub: "GitHub",
  HyperfluidOrganization: "HyperfluidOrganization",
  Oidc: "Oidc",
} as const;
export type ConnectionPreset = (typeof ConnectionPreset)[keyof typeof ConnectionPreset];

/** Converts `ConnectionPreset` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConnectionPresetSerializer = {
  parse(json: any, path = "$"): ConnectionPreset {
    return decodeString(json, path) as ConnectionPreset;
  },

  serialize(value: ConnectionPreset | (string & {})): any {
    return value;
  },
};
