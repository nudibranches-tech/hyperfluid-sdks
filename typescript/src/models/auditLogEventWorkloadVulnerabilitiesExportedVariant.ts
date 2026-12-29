// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkloadVulnerabilitiesExportedLog,
  WorkloadVulnerabilitiesExportedLogSerializer,
} from "./workloadVulnerabilitiesExportedLog.js";
/**
 * A member exported the vulnerabilities of the organization's workloads. The scope, the
 * format and counts: never a vulnerability. The actor is the request's `oauth_id`.
 */
export interface AuditLogEventWorkloadVulnerabilitiesExportedVariant {
  data: WorkloadVulnerabilitiesExportedLog;
  type: "workload_vulnerabilities_exported";
}

/** Converts `AuditLogEventWorkloadVulnerabilitiesExportedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventWorkloadVulnerabilitiesExportedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventWorkloadVulnerabilitiesExportedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: WorkloadVulnerabilitiesExportedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "workload_vulnerabilities_exported")
          : "workload_vulnerabilities_exported",
    };
  },

  serialize(value: AuditLogEventWorkloadVulnerabilitiesExportedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: WorkloadVulnerabilitiesExportedLogSerializer.serialize(value.data),
      type: value.type ?? "workload_vulnerabilities_exported",
    };
  },
};
