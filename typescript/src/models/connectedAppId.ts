// this file is @generated
import { decodeString } from "../decode.js";
/** An app users sign in to from their own tools, named by its client id. */
export const ConnectedAppId = {
  Hfctl: "hfctl",
  HfMcp: "hf-mcp",
  HfMcpHosted: "hf-mcp-hosted",
} as const;
export type ConnectedAppId = (typeof ConnectedAppId)[keyof typeof ConnectedAppId];

/** Converts `ConnectedAppId` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConnectedAppIdSerializer = {
  parse(json: any, path = "$"): ConnectedAppId {
    return decodeString(json, path) as ConnectedAppId;
  },

  serialize(value: ConnectedAppId | (string & {})): any {
    return value;
  },
};
