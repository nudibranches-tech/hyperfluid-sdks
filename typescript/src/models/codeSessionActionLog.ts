// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a write on a Code session by someone other than its
 * owner (ADR-0074).
 */
export interface CodeSessionActionLog {
  /** `delete`, `fork`. */
  action: string;
  harborId: string;
  /** The session owner's identity-provider id. */
  ownerUserId: string;
  sessionId: string;
}

/** Converts `CodeSessionActionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionActionLogSerializer = {
  parse(json: any, path = "$"): CodeSessionActionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "harbor_id", "owner_user_id", "session_id"]),
      action: decodeString(json["action"], path, "action"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      ownerUserId: decodeString(json["owner_user_id"], path, "owner_user_id"),
      sessionId: decodeString(json["session_id"], path, "session_id"),
    };
  },

  serialize(value: CodeSessionActionLog): any {
    return {
      ...extraProperties(value, ["action", "harborId", "ownerUserId", "sessionId"]),
      action: value.action,
      harbor_id: value.harborId,
      owner_user_id: value.ownerUserId,
      session_id: value.sessionId,
    };
  },
};
