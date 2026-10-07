// this file is @generated
import { extraProperties } from "../json.js";
import { type PermissionReply, PermissionReplySerializer } from "./permissionReply.js";

export interface PermissionReplyRequest {
  /** Optional human note forwarded to opencode (e.g. a reject reason). */
  message?: string | null | undefined;
  reply: PermissionReply;
}

/** Converts `PermissionReplyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionReplyRequestSerializer = {
  parse(json: any): PermissionReplyRequest {
    return {
      ...extraProperties(json, ["message", "reply"]),
      message: json["message"],
      reply: PermissionReplySerializer.parse(json["reply"]),
    };
  },

  serialize(value: PermissionReplyRequest): any {
    return {
      ...extraProperties(value, ["message", "reply"]),
      message: value.message,
      reply: PermissionReplySerializer.serialize(value.reply),
    };
  },
};
