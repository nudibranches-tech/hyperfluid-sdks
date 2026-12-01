// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestAppliedLog,
  AccessRequestAppliedLogSerializer,
} from "./accessRequestAppliedLog.js";
/** An approved access request was applied (a grant written, or already held). */
export interface AuditLogEventAccessRequestAppliedVariant {
  data: AccessRequestAppliedLog;
  type: "access_request_applied";
}

/** Converts `AuditLogEventAccessRequestAppliedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestAppliedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestAppliedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestAppliedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_applied")
          : "access_request_applied",
    };
  },

  serialize(value: AuditLogEventAccessRequestAppliedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestAppliedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_applied",
    };
  },
};
