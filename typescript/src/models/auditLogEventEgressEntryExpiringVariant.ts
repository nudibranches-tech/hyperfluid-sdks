// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressEntryExpiringLog,
  EgressEntryExpiringLogSerializer,
} from "./egressEntryExpiringLog.js";
/** An entry of the organization's egress list expires soon. */
export interface AuditLogEventEgressEntryExpiringVariant {
  data: EgressEntryExpiringLog;
  type: "egress_entry_expiring";
}

/** Converts `AuditLogEventEgressEntryExpiringVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressEntryExpiringVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressEntryExpiringVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressEntryExpiringLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "egress_entry_expiring")
          : "egress_entry_expiring",
    };
  },

  serialize(value: AuditLogEventEgressEntryExpiringVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressEntryExpiringLogSerializer.serialize(value.data),
      type: value.type ?? "egress_entry_expiring",
    };
  },
};
