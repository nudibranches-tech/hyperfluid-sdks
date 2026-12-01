// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestRejectedLog,
  AccessRequestRejectedLogSerializer,
} from "./accessRequestRejectedLog.js";
/** An access request was rejected. */
export interface AuditLogEventAccessRequestRejectedVariant {
  data: AccessRequestRejectedLog;
  type: "access_request_rejected";
}

/** Converts `AuditLogEventAccessRequestRejectedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestRejectedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestRejectedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestRejectedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_rejected")
          : "access_request_rejected",
    };
  },

  serialize(value: AuditLogEventAccessRequestRejectedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestRejectedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_rejected",
    };
  },
};
