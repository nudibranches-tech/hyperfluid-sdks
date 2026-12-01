// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TemporaryGrantExpiredLog,
  TemporaryGrantExpiredLogSerializer,
} from "./temporaryGrantExpiredLog.js";
/** A temporary grant reached its end and was deleted. */
export interface AuditLogEventTemporaryGrantExpiredVariant {
  data: TemporaryGrantExpiredLog;
  type: "temporary_grant_expired";
}

/** Converts `AuditLogEventTemporaryGrantExpiredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventTemporaryGrantExpiredVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventTemporaryGrantExpiredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: TemporaryGrantExpiredLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "temporary_grant_expired")
          : "temporary_grant_expired",
    };
  },

  serialize(value: AuditLogEventTemporaryGrantExpiredVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: TemporaryGrantExpiredLogSerializer.serialize(value.data),
      type: value.type ?? "temporary_grant_expired",
    };
  },
};
