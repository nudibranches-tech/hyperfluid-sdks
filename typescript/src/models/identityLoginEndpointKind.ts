// this file is @generated
import { decodeString } from "../decode.js";

export const IdentityLoginEndpointKind = {
  Internal: "internal",
  Internet: "internet",
} as const;
export type IdentityLoginEndpointKind =
  (typeof IdentityLoginEndpointKind)[keyof typeof IdentityLoginEndpointKind];

/** Converts `IdentityLoginEndpointKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityLoginEndpointKindSerializer = {
  parse(json: any, path = "$"): IdentityLoginEndpointKind {
    return decodeString(json, path) as IdentityLoginEndpointKind;
  },

  serialize(value: IdentityLoginEndpointKind | (string & {})): any {
    return value;
  },
};
