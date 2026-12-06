// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRelinquishedLog,
  AccessRelinquishedLogSerializer,
} from "./accessRelinquishedLog.js";
/** The requester gave back the access a request wrote. */
export interface AuditLogEventAccessRelinquishedVariant {
  data: AccessRelinquishedLog;
  type: "access_relinquished";
}

/** Converts `AuditLogEventAccessRelinquishedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRelinquishedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRelinquishedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRelinquishedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_relinquished")
          : "access_relinquished",
    };
  },

  serialize(value: AuditLogEventAccessRelinquishedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRelinquishedLogSerializer.serialize(value.data),
      type: value.type ?? "access_relinquished",
    };
  },
};
