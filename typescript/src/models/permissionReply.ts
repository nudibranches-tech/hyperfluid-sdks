// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How the user answered an opencode permission prompt. Mirrors opencode's
 * reply endpoint contract: `once` allows this single invocation, `always`
 * allows future invocations of the same action, `reject` denies it. Invalid
 * values are rejected at deserialize time so the BFF never forwards garbage.
 */
export const PermissionReply = {
  Once: "once",
  Always: "always",
  Reject: "reject",
} as const;
export type PermissionReply = (typeof PermissionReply)[keyof typeof PermissionReply];

/** Converts `PermissionReply` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionReplySerializer = {
  parse(json: any, path = "$"): PermissionReply {
    return decodeString(json, path) as PermissionReply;
  },

  serialize(value: PermissionReply | (string & {})): any {
    return value;
  },
};
