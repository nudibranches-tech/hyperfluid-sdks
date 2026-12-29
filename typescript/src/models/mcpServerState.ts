// this file is @generated
import { decodeString } from "../decode.js";

export const McpServerState = {
  Ready: "ready",
  Suspended: "suspended",
  CredentialMissing: "credential_missing",
  AddressChanged: "address_changed",
  NoToolEnabled: "no_tool_enabled",
  PlatformNotReady: "platform_not_ready",
  NoLongerOffered: "no_longer_offered",
  Pending: "pending",
  Deleting: "deleting",
  Invalid: "invalid",
} as const;
export type McpServerState = (typeof McpServerState)[keyof typeof McpServerState];

/** Converts `McpServerState` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerStateSerializer = {
  parse(json: any, path = "$"): McpServerState {
    return decodeString(json, path) as McpServerState;
  },

  serialize(value: McpServerState | (string & {})): any {
    return value;
  },
};
