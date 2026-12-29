// this file is @generated
import { decodeString } from "../decode.js";
/** Where a credential stands. */
export const McpCredentialState = {
  NotNeeded: "not_needed",
  Missing: "missing",
  Pending: "pending",
  Ready: "ready",
  AddressChanged: "address_changed",
  Invalid: "invalid",
  StoreUnavailable: "store_unavailable",
} as const;
export type McpCredentialState =
  (typeof McpCredentialState)[keyof typeof McpCredentialState];

/** Converts `McpCredentialState` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCredentialStateSerializer = {
  parse(json: any, path = "$"): McpCredentialState {
    return decodeString(json, path) as McpCredentialState;
  },

  serialize(value: McpCredentialState | (string & {})): any {
    return value;
  },
};
