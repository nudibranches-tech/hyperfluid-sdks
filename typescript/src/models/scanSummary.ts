// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ScanStatus, ScanStatusSerializer } from "./scanStatus.js";
import {
  type VulnerabilityCounts,
  VulnerabilityCountsSerializer,
} from "./vulnerabilityCounts.js";
/**
 * Lightweight projection for read-views (catalog/tag badges) and list endpoints
 * — never carries the full `report` blob.
 */
export interface ScanSummary {
  counts: VulnerabilityCounts;
  digest: string;
  scannedAt?: Date | null | undefined;
  severityMax?: string | null | undefined;
  status: ScanStatus | (string & {});
}

/** Converts `ScanSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanSummarySerializer = {
  parse(json: any, path = "$"): ScanSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "counts",
        "digest",
        "scanned_at",
        "severity_max",
        "status",
      ]),
      counts: VulnerabilityCountsSerializer.parse(
        json["counts"],
        decodePath(path, "counts")
      ),
      digest: decodeString(json["digest"], path, "digest"),
      scannedAt:
        json["scanned_at"] != null
          ? decodeDateTime(json["scanned_at"], path, "scanned_at")
          : json["scanned_at"],
      severityMax:
        json["severity_max"] != null
          ? decodeString(json["severity_max"], path, "severity_max")
          : json["severity_max"],
      status: ScanStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: ScanSummary): any {
    return {
      ...extraProperties(value, [
        "counts",
        "digest",
        "scannedAt",
        "severityMax",
        "status",
      ]),
      counts: VulnerabilityCountsSerializer.serialize(value.counts),
      digest: value.digest,
      scanned_at: value.scannedAt,
      severity_max: value.severityMax,
      status: ScanStatusSerializer.serialize(value.status),
    };
  },
};
