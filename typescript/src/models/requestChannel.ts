// this file is @generated
import { decodeString } from "../decode.js";
/** How a request reached the API (ADR-0077 cycle 2, B10). */
export const RequestChannel = {
  Console: "console",
  Cli: "cli",
  Link: "link",
} as const;
export type RequestChannel = (typeof RequestChannel)[keyof typeof RequestChannel];

/** Converts `RequestChannel` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestChannelSerializer = {
  parse(json: any, path = "$"): RequestChannel {
    return decodeString(json, path) as RequestChannel;
  },

  serialize(value: RequestChannel | (string & {})): any {
    return value;
  },
};
