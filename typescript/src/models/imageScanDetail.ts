// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  /** Highest CVSS score among the stored findings. */
  cvssMax?: number | null | undefined;
  digest: string;
  error?: string | null | undefined;
  findings?: Finding[] | null | undefined;
  findingsTruncated: boolean;
  fixable: FixableCounts;
  imageRef: string;
  runningIn: WorkloadRef[];
  scanState: ScanState | (string & {});
  scannedAt?: Date | null | undefined;
  /** `trivy` | `grype` — the backend of the last scan (ADR-0055 §4). */
  scanner?: string | null | undefined;
  scannerVersion?: string | null | undefined;
  severityMax?: string | null | undefined;
  sharedFromRegistryScan?: boolean | undefined;
  status: ScanStatus | (string & {});
  trigger: WorkloadScanTrigger | (string & {});
  vulnDbUpdatedAt?: Date | null | undefined;
}

/** Converts `ImageScanDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageScanDetailSerializer = {
  parse(json: any, path = "$"): ImageScanDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "counts",
        "cvss_max",
        "digest",
        "error",
        "findings",
        "findings_truncated",
        "fixable",
        "image_ref",
        "running_in",
        "scan_state",
        "scanned_at",
        "scanner",
        "scanner_version",
        "severity_max",
        "shared_from_registry_scan",
        "status",
        "trigger",
        "vuln_db_updated_at",
      ]),
      counts: VulnerabilityCountsSerializer.parse(
        json["counts"],
        decodePath(path, "counts")
      ),
      cvssMax:
        json["cvss_max"] != null
          ? decodeNumber(json["cvss_max"], path, "cvss_max")
          : json["cvss_max"],
      digest: decodeString(json["digest"], path, "digest"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      findings:
        json["findings"] != null
          ? decodeList(
              json["findings"],
              path,
              "findings",
              (item: any, p: string, i: number) =>
                FindingSerializer.parse(item, decodePath(p, i))
            )
          : json["findings"],
      findingsTruncated: decodeBoolean(
        json["findings_truncated"],
        path,
        "findings_truncated"
      ),
      fixable: FixableCountsSerializer.parse(
        json["fixable"],
        decodePath(path, "fixable")
      ),
      imageRef: decodeString(json["image_ref"], path, "image_ref"),
      runningIn: decodeList(
        json["running_in"],
        path,
        "running_in",
        (item: any, p: string, i: number) =>
          WorkloadRefSerializer.parse(item, decodePath(p, i))
      ),
      scanState: ScanStateSerializer.parse(
        json["scan_state"],
        decodePath(path, "scan_state")
      ),
      scannedAt:
        json["scanned_at"] != null
          ? decodeDateTime(json["scanned_at"], path, "scanned_at")
          : json["scanned_at"],
      scanner:
        json["scanner"] != null
          ? decodeString(json["scanner"], path, "scanner")
          : json["scanner"],
      scannerVersion:
        json["scanner_version"] != null
          ? decodeString(json["scanner_version"], path, "scanner_version")
          : json["scanner_version"],
      severityMax:
        json["severity_max"] != null
          ? decodeString(json["severity_max"], path, "severity_max")
          : json["severity_max"],
      sharedFromRegistryScan:
        json["shared_from_registry_scan"] != null
          ? decodeBoolean(
              json["shared_from_registry_scan"],
              path,
              "shared_from_registry_scan"
            )
          : undefined,
      status: ScanStatusSerializer.parse(json["status"], decodePath(path, "status")),
      trigger: WorkloadScanTriggerSerializer.parse(
        json["trigger"],
        decodePath(path, "trigger")
      ),
      vulnDbUpdatedAt:
        json["vuln_db_updated_at"] != null
          ? decodeDateTime(json["vuln_db_updated_at"], path, "vuln_db_updated_at")
          : json["vuln_db_updated_at"],
    };
  },

  serialize(value: ImageScanDetail): any {
    return {
      ...extraProperties(value, [
        "counts",
        "cvssMax",
        "digest",
        "error",
        "findings",
        "findingsTruncated",
        "fixable",
        "imageRef",
        "runningIn",
        "scanState",
        "scannedAt",
        "scanner",
        "scannerVersion",
        "severityMax",
        "sharedFromRegistryScan",
        "status",
        "trigger",
        "vulnDbUpdatedAt",
      ]),
      counts: VulnerabilityCountsSerializer.serialize(value.counts),
      cvss_max: value.cvssMax,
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
      scanner: value.scanner,
      scanner_version: value.scannerVersion,
      severity_max: value.severityMax,
      shared_from_registry_scan: value.sharedFromRegistryScan,
      status: ScanStatusSerializer.serialize(value.status),
      trigger: WorkloadScanTriggerSerializer.serialize(value.trigger),
      vuln_db_updated_at: value.vulnDbUpdatedAt,
    };
  },
};
