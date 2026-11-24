// this file is @generated
import { decodeString } from "../decode.js";
/** Which kind of principal a port-forward session runs as. */
export const PortForwardPrincipalKind = {
  User: "user",
  ServiceAccount: "service_account",
} as const;
export type PortForwardPrincipalKind =
  (typeof PortForwardPrincipalKind)[keyof typeof PortForwardPrincipalKind];

/** Converts `PortForwardPrincipalKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortForwardPrincipalKindSerializer = {
  parse(json: any, path = "$"): PortForwardPrincipalKind {
    return decodeString(json, path) as PortForwardPrincipalKind;
  },

  serialize(value: PortForwardPrincipalKind | (string & {})): any {
    return value;
  },
};
