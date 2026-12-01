// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestApplyFailedLog,
  AccessRequestApplyFailedLogSerializer,
} from "./accessRequestApplyFailedLog.js";
/** Applying an approved access request failed. */
export interface AuditLogEventAccessRequestApplyFailedVariant {
  data: AccessRequestApplyFailedLog;
  type: "access_request_apply_failed";
}

/** Converts `AuditLogEventAccessRequestApplyFailedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestApplyFailedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestApplyFailedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestApplyFailedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_apply_failed")
          : "access_request_apply_failed",
    };
  },

  serialize(value: AuditLogEventAccessRequestApplyFailedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestApplyFailedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_apply_failed",
    };
  },
};
