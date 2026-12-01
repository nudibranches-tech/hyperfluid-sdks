// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestExpiredLog,
  AccessRequestExpiredLogSerializer,
} from "./accessRequestExpiredLog.js";
/** An open access request passed its deadline without a decision. */
export interface AuditLogEventAccessRequestExpiredVariant {
  data: AccessRequestExpiredLog;
  type: "access_request_expired";
}

/** Converts `AuditLogEventAccessRequestExpiredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestExpiredVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestExpiredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestExpiredLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_expired")
          : "access_request_expired",
    };
  },

  serialize(value: AuditLogEventAccessRequestExpiredVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestExpiredLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_expired",
    };
  },
};
