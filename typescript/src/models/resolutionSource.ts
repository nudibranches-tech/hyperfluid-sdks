// this file is @generated
import { decodeString } from "../decode.js";
/** The level that answered. */
export const ResolutionSource = {
  Explicit: "Explicit",
  HarborDefault: "HarborDefault",
  OrganizationDefault: "OrganizationDefault",
  PlatformDefault: "PlatformDefault",
  HelmFallback: "HelmFallback",
  ClusterDefault: "ClusterDefault",
} as const;
export type ResolutionSource = (typeof ResolutionSource)[keyof typeof ResolutionSource];

/** Converts `ResolutionSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolutionSourceSerializer = {
  parse(json: any, path = "$"): ResolutionSource {
    return decodeString(json, path) as ResolutionSource;
  },

  serialize(value: ResolutionSource | (string & {})): any {
    return value;
  },
};
