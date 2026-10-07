// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  status: ScanStatus;
}

/** Converts `ScanSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanSummarySerializer = {
  parse(json: any): ScanSummary {
    return {
      ...extraProperties(json, [
        "counts",
        "digest",
        "scanned_at",
        "severity_max",
        "status",
      ]),
      counts: VulnerabilityCountsSerializer.parse(json["counts"]),
      digest: json["digest"],
      scannedAt:
        json["scanned_at"] != null
          ? parseDateTime(json["scanned_at"])
          : json["scanned_at"],
      severityMax: json["severity_max"],
      status: ScanStatusSerializer.parse(json["status"]),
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
