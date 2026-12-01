// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestRetriedLog,
  AccessRequestRetriedLogSerializer,
} from "./accessRequestRetriedLog.js";
/** An approver put an access request that failed to apply back in the apply queue. */
export interface AuditLogEventAccessRequestRetriedVariant {
  data: AccessRequestRetriedLog;
  type: "access_request_retried";
}

/** Converts `AuditLogEventAccessRequestRetriedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestRetriedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestRetriedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestRetriedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_retried")
          : "access_request_retried",
    };
  },

  serialize(value: AuditLogEventAccessRequestRetriedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestRetriedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_retried",
    };
  },
};
