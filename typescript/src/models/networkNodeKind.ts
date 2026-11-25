// this file is @generated
import { decodeString } from "../decode.js";

export const NetworkNodeKind = {
  Resource: "resource",
  External: "external",
  Gateway: "gateway",
  Platform: "platform",
  Restricted: "restricted",
} as const;
export type NetworkNodeKind = (typeof NetworkNodeKind)[keyof typeof NetworkNodeKind];

/** Converts `NetworkNodeKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkNodeKindSerializer = {
  parse(json: any, path = "$"): NetworkNodeKind {
    return decodeString(json, path) as NetworkNodeKind;
  },

  serialize(value: NetworkNodeKind | (string & {})): any {
    return value;
  },
};
