// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ScanStatus, ScanStatusSerializer } from "./scanStatus.js";
import { type ScanTrigger, ScanTriggerSerializer } from "./scanTrigger.js";
import {
  type VulnerabilityCounts,
  VulnerabilityCountsSerializer,
} from "./vulnerabilityCounts.js";
/**
 * A persisted image scan — one row per `(registry_id, digest)`. The `report`
 * is the full Trivy JSON; the read-views and the API surface only the summary
 * projection ([`ScanSummary`]).
 */
export interface ImageScan {
  counts: VulnerabilityCounts;
  createdAt: Date;
  digest: string;
  error?: string | null | undefined;
  id: string;
  registryId: string;
  /** Full Trivy JSON report; `None` until published / on failure. */
  report?: unknown | undefined;
  repository: string;
  scannedAt?: Date | null | undefined;
  scannerVersion?: string | null | undefined;
  /**
   * Most severe non-empty bucket as the canonical UPPERCASE token
   * (`CRITICAL`/`HIGH`/…); `None` when clean or not yet scanned.
   */
  severityMax?: string | null | undefined;
  status: ScanStatus;
  trigger: ScanTrigger;
  updatedAt: Date;
}

/** Converts `ImageScan` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageScanSerializer = {
  parse(json: any): ImageScan {
    return {
      ...extraProperties(json, [
        "counts",
        "created_at",
        "digest",
        "error",
        "id",
        "registry_id",
        "report",
        "repository",
        "scanned_at",
        "scanner_version",
        "severity_max",
        "status",
        "trigger",
        "updated_at",
      ]),
      counts: VulnerabilityCountsSerializer.parse(json["counts"]),
      createdAt: parseDateTime(json["created_at"]),
      digest: json["digest"],
      error: json["error"],
      id: json["id"],
      registryId: json["registry_id"],
      report: json["report"],
      repository: json["repository"],
      scannedAt:
        json["scanned_at"] != null
          ? parseDateTime(json["scanned_at"])
          : json["scanned_at"],
      scannerVersion: json["scanner_version"],
      severityMax: json["severity_max"],
      status: ScanStatusSerializer.parse(json["status"]),
      trigger: ScanTriggerSerializer.parse(json["trigger"]),
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ImageScan): any {
    return {
      ...extraProperties(value, [
        "counts",
        "createdAt",
        "digest",
        "error",
        "id",
        "registryId",
        "report",
        "repository",
        "scannedAt",
        "scannerVersion",
        "severityMax",
        "status",
        "trigger",
        "updatedAt",
      ]),
      counts: VulnerabilityCountsSerializer.serialize(value.counts),
      created_at: value.createdAt,
      digest: value.digest,
      error: value.error,
      id: value.id,
      registry_id: value.registryId,
      report: value.report,
      repository: value.repository,
      scanned_at: value.scannedAt,
      scanner_version: value.scannerVersion,
      severity_max: value.severityMax,
      status: ScanStatusSerializer.serialize(value.status),
      trigger: ScanTriggerSerializer.serialize(value.trigger),
      updated_at: value.updatedAt,
    };
  },
};
