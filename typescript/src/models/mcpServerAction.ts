// this file is @generated
import { decodeString } from "../decode.js";
/** What a member did to a tool server of their organization. */
export const McpServerAction = {
  Enabled: "enabled",
  Updated: "updated",
  Suspended: "suspended",
  Resumed: "resumed",
  Removed: "removed",
  CredentialSet: "credential_set",
  CredentialRemoved: "credential_removed",
} as const;
export type McpServerAction = (typeof McpServerAction)[keyof typeof McpServerAction];

/** Converts `McpServerAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerActionSerializer = {
  parse(json: any, path = "$"): McpServerAction {
    return decodeString(json, path) as McpServerAction;
  },

  serialize(value: McpServerAction | (string & {})): any {
    return value;
  },
};
