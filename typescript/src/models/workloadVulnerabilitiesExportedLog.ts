// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Audit payload for an export of the vulnerabilities of an organization's workloads. */
export interface WorkloadVulnerabilitiesExportedLog {
  /** `json`, `csv` or `markdown`. */
  format: string;
  /** The exported environment; absent when the export covers all of them. */
  harborId?: string | null | undefined;
  /** How many vulnerabilities it carried. */
  vulnerabilities: number;
  /** How many workloads the export covered. */
  workloads: number;
}

/** Converts `WorkloadVulnerabilitiesExportedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadVulnerabilitiesExportedLogSerializer = {
  parse(json: any, path = "$"): WorkloadVulnerabilitiesExportedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["format", "harbor_id", "vulnerabilities", "workloads"]),
      format: decodeString(json["format"], path, "format"),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      vulnerabilities: decodeInteger(json["vulnerabilities"], path, "vulnerabilities"),
      workloads: decodeInteger(json["workloads"], path, "workloads"),
    };
  },

  serialize(value: WorkloadVulnerabilitiesExportedLog): any {
    return {
      ...extraProperties(value, ["format", "harborId", "vulnerabilities", "workloads"]),
      format: value.format,
      harbor_id: value.harborId,
      vulnerabilities: value.vulnerabilities,
      workloads: value.workloads,
    };
  },
};
