// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DirectAccessChangedLog,
  DirectAccessChangedLogSerializer,
} from "./directAccessChangedLog.js";
/** Access was changed outside an access request: one record per direct change. */
export interface AuditLogEventDirectAccessChangedVariant {
  data: DirectAccessChangedLog;
  type: "direct_access_changed";
}

/** Converts `AuditLogEventDirectAccessChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventDirectAccessChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventDirectAccessChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: DirectAccessChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "direct_access_changed")
          : "direct_access_changed",
    };
  },

  serialize(value: AuditLogEventDirectAccessChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: DirectAccessChangedLogSerializer.serialize(value.data),
      type: value.type ?? "direct_access_changed",
    };
  },
};
