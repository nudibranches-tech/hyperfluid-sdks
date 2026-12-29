// this file is @generated
import { decodeString } from "../decode.js";

export const McpCallerKind = {
  ApiKey: "api_key",
  ServiceAccount: "service_account",
} as const;
export type McpCallerKind = (typeof McpCallerKind)[keyof typeof McpCallerKind];

/** Converts `McpCallerKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCallerKindSerializer = {
  parse(json: any, path = "$"): McpCallerKind {
    return decodeString(json, path) as McpCallerKind;
  },

  serialize(value: McpCallerKind | (string & {})): any {
    return value;
  },
};
