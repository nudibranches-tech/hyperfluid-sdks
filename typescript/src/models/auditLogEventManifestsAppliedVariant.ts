// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManifestsAppliedLog,
  ManifestsAppliedLogSerializer,
} from "./manifestsAppliedLog.js";
/**
 * A caller applied (or dry-ran) a set of manifests to an environment
 * (`manifests/apply`, ADR-0072). Counts only: never a document.
 */
export interface AuditLogEventManifestsAppliedVariant {
  data: ManifestsAppliedLog;
  type: "manifests_applied";
}

/** Converts `AuditLogEventManifestsAppliedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManifestsAppliedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventManifestsAppliedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ManifestsAppliedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "manifests_applied")
          : "manifests_applied",
    };
  },

  serialize(value: AuditLogEventManifestsAppliedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ManifestsAppliedLogSerializer.serialize(value.data),
      type: value.type ?? "manifests_applied",
    };
  },
};
