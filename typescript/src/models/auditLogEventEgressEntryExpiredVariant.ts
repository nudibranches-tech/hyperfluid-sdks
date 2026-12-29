// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressEntryExpiredLog,
  EgressEntryExpiredLogSerializer,
} from "./egressEntryExpiredLog.js";
/** An entry of the organization's egress list expired and was removed. */
export interface AuditLogEventEgressEntryExpiredVariant {
  data: EgressEntryExpiredLog;
  type: "egress_entry_expired";
}

/** Converts `AuditLogEventEgressEntryExpiredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressEntryExpiredVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressEntryExpiredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressEntryExpiredLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "egress_entry_expired")
          : "egress_entry_expired",
    };
  },

  serialize(value: AuditLogEventEgressEntryExpiredVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressEntryExpiredLogSerializer.serialize(value.data),
      type: value.type ?? "egress_entry_expired",
    };
  },
};
