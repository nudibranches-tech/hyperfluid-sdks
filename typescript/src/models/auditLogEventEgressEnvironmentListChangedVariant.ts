// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressEnvironmentListChangedLog,
  EgressEnvironmentListChangedLogSerializer,
} from "./egressEnvironmentListChangedLog.js";
/** An environment's egress list changed. */
export interface AuditLogEventEgressEnvironmentListChangedVariant {
  data: EgressEnvironmentListChangedLog;
  type: "egress_environment_list_changed";
}

/** Converts `AuditLogEventEgressEnvironmentListChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressEnvironmentListChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressEnvironmentListChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressEnvironmentListChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "egress_environment_list_changed")
          : "egress_environment_list_changed",
    };
  },

  serialize(value: AuditLogEventEgressEnvironmentListChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressEnvironmentListChangedLogSerializer.serialize(value.data),
      type: value.type ?? "egress_environment_list_changed",
    };
  },
};
