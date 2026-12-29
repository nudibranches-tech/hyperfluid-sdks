// this file is @generated
import { decodeString } from "../decode.js";
/** Principal kinds the gateway attributes usage to. */
export const AiUsagePrincipalType = {
  ApiKey: "api_key",
  ServiceAccount: "service_account",
  User: "user",
  Peer: "peer",
  Unknown: "unknown",
} as const;
export type AiUsagePrincipalType =
  (typeof AiUsagePrincipalType)[keyof typeof AiUsagePrincipalType];

/** Converts `AiUsagePrincipalType` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsagePrincipalTypeSerializer = {
  parse(json: any, path = "$"): AiUsagePrincipalType {
    return decodeString(json, path) as AiUsagePrincipalType;
  },

  serialize(value: AiUsagePrincipalType | (string & {})): any {
    return value;
  },
};
