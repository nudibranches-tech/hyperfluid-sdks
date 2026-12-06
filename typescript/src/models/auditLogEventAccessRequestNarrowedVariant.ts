// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestNarrowedLog,
  AccessRequestNarrowedLogSerializer,
} from "./accessRequestNarrowedLog.js";
/** An access request was rejected. */
export interface AuditLogEventAccessRequestNarrowedVariant {
  data: AccessRequestNarrowedLog;
  type: "access_request_narrowed";
}

/** Converts `AuditLogEventAccessRequestNarrowedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestNarrowedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestNarrowedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestNarrowedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_narrowed")
          : "access_request_narrowed",
    };
  },

  serialize(value: AuditLogEventAccessRequestNarrowedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestNarrowedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_narrowed",
    };
  },
};
