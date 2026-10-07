// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type Finding, FindingSerializer } from "./finding.js";
import { type FixableCounts, FixableCountsSerializer } from "./fixableCounts.js";
import { type ScanState, ScanStateSerializer } from "./scanState.js";
import { type ScanStatus, ScanStatusSerializer } from "./scanStatus.js";
import {
  type VulnerabilityCounts,
  VulnerabilityCountsSerializer,
} from "./vulnerabilityCounts.js";
import { type WorkloadRef, WorkloadRefSerializer } from "./workloadRef.js";
import {
  type WorkloadScanTrigger,
  WorkloadScanTriggerSerializer,
} from "./workloadScanTrigger.js";
/**
 * One digest's detail, as embedded in a `WorkloadDetail` or returned
 * standalone from `GET /images/{digest}`.
 */
export interface ImageScanDetail {
  counts: VulnerabilityCounts;
  digest: string;
  error?: string | null | undefined;
  findings?: Finding[] | null | undefined;
  findingsTruncated: boolean;
  fixable: FixableCounts;
  imageRef: string;
  runningIn: WorkloadRef[];
  scanState: ScanState;
  scannedAt?: Date | null | undefined;
  scannerVersion?: string | null | undefined;
  severityMax?: string | null | undefined;
  sharedFromRegistryScan?: boolean | undefined;
  status: ScanStatus;
  trigger: WorkloadScanTrigger;
  vulnDbUpdatedAt?: Date | null | undefined;
}

/** Converts `ImageScanDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageScanDetailSerializer = {
  parse(json: any): ImageScanDetail {
    return {
      ...extraProperties(json, [
        "counts",
        "digest",
        "error",
        "findings",
        "findings_truncated",
        "fixable",
        "image_ref",
        "running_in",
        "scan_state",
        "scanned_at",
        "scanner_version",
        "severity_max",
        "shared_from_registry_scan",
        "status",
        "trigger",
        "vuln_db_updated_at",
      ]),
      counts: VulnerabilityCountsSerializer.parse(json["counts"]),
      digest: json["digest"],
      error: json["error"],
      findings:
        json["findings"] != null
          ? json["findings"].map((item: any) => FindingSerializer.parse(item))
          : json["findings"],
      findingsTruncated: json["findings_truncated"],
      fixable: FixableCountsSerializer.parse(json["fixable"]),
      imageRef: json["image_ref"],
      runningIn: json["running_in"].map((item: any) => WorkloadRefSerializer.parse(item)),
      scanState: ScanStateSerializer.parse(json["scan_state"]),
      scannedAt:
        json["scanned_at"] != null
          ? parseDateTime(json["scanned_at"])
          : json["scanned_at"],
      scannerVersion: json["scanner_version"],
      severityMax: json["severity_max"],
      sharedFromRegistryScan: json["shared_from_registry_scan"],
      status: ScanStatusSerializer.parse(json["status"]),
      trigger: WorkloadScanTriggerSerializer.parse(json["trigger"]),
      vulnDbUpdatedAt:
        json["vuln_db_updated_at"] != null
          ? parseDateTime(json["vuln_db_updated_at"])
          : json["vuln_db_updated_at"],
    };
  },

  serialize(value: ImageScanDetail): any {
    return {
      ...extraProperties(value, [
        "counts",
        "digest",
        "error",
        "findings",
        "findingsTruncated",
        "fixable",
        "imageRef",
        "runningIn",
        "scanState",
        "scannedAt",
        "scannerVersion",
        "severityMax",
        "sharedFromRegistryScan",
        "status",
        "trigger",
        "vulnDbUpdatedAt",
      ]),
      counts: VulnerabilityCountsSerializer.serialize(value.counts),
      digest: value.digest,
      error: value.error,
      findings:
        value.findings != null
          ? value.findings.map((item: any) => FindingSerializer.serialize(item))
          : value.findings,
      findings_truncated: value.findingsTruncated,
      fixable: FixableCountsSerializer.serialize(value.fixable),
      image_ref: value.imageRef,
      running_in: value.runningIn.map((item: any) =>
        WorkloadRefSerializer.serialize(item)
      ),
      scan_state: ScanStateSerializer.serialize(value.scanState),
      scanned_at: value.scannedAt,
      scanner_version: value.scannerVersion,
      severity_max: value.severityMax,
      shared_from_registry_scan: value.sharedFromRegistryScan,
      status: ScanStatusSerializer.serialize(value.status),
      trigger: WorkloadScanTriggerSerializer.serialize(value.trigger),
      vuln_db_updated_at: value.vulnDbUpdatedAt,
    };
  },
};
