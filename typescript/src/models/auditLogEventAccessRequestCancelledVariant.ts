// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestCancelledLog,
  AccessRequestCancelledLogSerializer,
} from "./accessRequestCancelledLog.js";
/** The requester withdrew an open access request. */
export interface AuditLogEventAccessRequestCancelledVariant {
  data: AccessRequestCancelledLog;
  type: "access_request_cancelled";
}

/** Converts `AuditLogEventAccessRequestCancelledVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestCancelledVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestCancelledVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestCancelledLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_cancelled")
          : "access_request_cancelled",
    };
  },

  serialize(value: AuditLogEventAccessRequestCancelledVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestCancelledLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_cancelled",
    };
  },
};
