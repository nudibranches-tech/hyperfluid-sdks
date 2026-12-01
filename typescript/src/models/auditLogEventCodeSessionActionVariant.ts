// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodeSessionActionLog,
  CodeSessionActionLogSerializer,
} from "./codeSessionActionLog.js";
/**
 * A member acted on a Code session they do not own (ADR-0074): an
 * environment owner deleting it, a teammate forking it. Ids and the
 * action only; the actor is the enclosing request's `oauth_id`.
 */
export interface AuditLogEventCodeSessionActionVariant {
  data: CodeSessionActionLog;
  type: "code_session_action";
}

/** Converts `AuditLogEventCodeSessionActionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventCodeSessionActionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventCodeSessionActionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: CodeSessionActionLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "code_session_action")
          : "code_session_action",
    };
  },

  serialize(value: AuditLogEventCodeSessionActionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: CodeSessionActionLogSerializer.serialize(value.data),
      type: value.type ?? "code_session_action",
    };
  },
};
