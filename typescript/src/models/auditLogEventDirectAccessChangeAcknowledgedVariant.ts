// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DirectAccessChangeAcknowledgedLog,
  DirectAccessChangeAcknowledgedLogSerializer,
} from "./directAccessChangeAcknowledgedLog.js";
/** A member acknowledged a direct change of access. */
export interface AuditLogEventDirectAccessChangeAcknowledgedVariant {
  data: DirectAccessChangeAcknowledgedLog;
  type: "direct_access_change_acknowledged";
}

/** Converts `AuditLogEventDirectAccessChangeAcknowledgedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventDirectAccessChangeAcknowledgedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventDirectAccessChangeAcknowledgedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: DirectAccessChangeAcknowledgedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "direct_access_change_acknowledged")
          : "direct_access_change_acknowledged",
    };
  },

  serialize(value: AuditLogEventDirectAccessChangeAcknowledgedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: DirectAccessChangeAcknowledgedLogSerializer.serialize(value.data),
      type: value.type ?? "direct_access_change_acknowledged",
    };
  },
};
