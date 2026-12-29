// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressListChangedLog,
  EgressListChangedLogSerializer,
} from "./egressListChangedLog.js";
/** An egress list of an environment was created, edited or deleted. */
export interface AuditLogEventEgressListChangedVariant {
  data: EgressListChangedLog;
  type: "egress_list_changed";
}

/** Converts `AuditLogEventEgressListChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressListChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressListChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressListChangedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "egress_list_changed")
          : "egress_list_changed",
    };
  },

  serialize(value: AuditLogEventEgressListChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressListChangedLogSerializer.serialize(value.data),
      type: value.type ?? "egress_list_changed",
    };
  },
};
