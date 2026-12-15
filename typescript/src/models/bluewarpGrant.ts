// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A capability of a Bluewarp session. Increment 1 signs `view` and
 * `control`; the four channel grants are reserved and refused by the signer.
 */
export const BluewarpGrant = {
  View: "view",
  Control: "control",
  ClipboardToHost: "clipboard_to_host",
  ClipboardFromHost: "clipboard_from_host",
  FileToHost: "file_to_host",
  FileFromHost: "file_from_host",
} as const;
export type BluewarpGrant = (typeof BluewarpGrant)[keyof typeof BluewarpGrant];

/** Converts `BluewarpGrant` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpGrantSerializer = {
  parse(json: any, path = "$"): BluewarpGrant {
    return decodeString(json, path) as BluewarpGrant;
  },

  serialize(value: BluewarpGrant | (string & {})): any {
    return value;
  },
};
