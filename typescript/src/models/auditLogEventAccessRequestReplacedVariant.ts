// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestReplacedLog,
  AccessRequestReplacedLogSerializer,
} from "./accessRequestReplacedLog.js";
/** The requester replaced an open access request with a new one. */
export interface AuditLogEventAccessRequestReplacedVariant {
  data: AccessRequestReplacedLog;
  type: "access_request_replaced";
}

/** Converts `AuditLogEventAccessRequestReplacedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestReplacedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestReplacedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestReplacedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_replaced")
          : "access_request_replaced",
    };
  },

  serialize(value: AuditLogEventAccessRequestReplacedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestReplacedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_replaced",
    };
  },
};
