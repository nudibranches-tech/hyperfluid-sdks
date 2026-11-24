// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PortForwardLog, PortForwardLogSerializer } from "./portForwardLog.js";
/**
 * A port-forward session (ADR-0062) was opened, is still open (a periodic
 * `active` row with the bytes so far), or closed. Generic across the kinds
 * a tunnel can reach (`target_kind`); the console writes every row from
 * its session table, and a session whose relay vanished is closed `lost`.
 */
export interface AuditLogEventPortForwardVariant {
  data: PortForwardLog;
  type: "port_forward";
}

/** Converts `AuditLogEventPortForwardVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventPortForwardVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventPortForwardVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: PortForwardLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "port_forward")
          : "port_forward",
    };
  },

  serialize(value: AuditLogEventPortForwardVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: PortForwardLogSerializer.serialize(value.data),
      type: value.type ?? "port_forward",
    };
  },
};
