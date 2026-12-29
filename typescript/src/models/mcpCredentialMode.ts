// this file is @generated
import { decodeString } from "../decode.js";
/** Which credential a call uses. */
export const McpCredentialMode = {
  None: "none",
  Organization: "organization",
  Platform: "platform",
} as const;
export type McpCredentialMode =
  (typeof McpCredentialMode)[keyof typeof McpCredentialMode];

/** Converts `McpCredentialMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCredentialModeSerializer = {
  parse(json: any, path = "$"): McpCredentialMode {
    return decodeString(json, path) as McpCredentialMode;
  },

  serialize(value: McpCredentialMode | (string & {})): any {
    return value;
  },
};
