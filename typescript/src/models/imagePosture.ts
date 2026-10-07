// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type FixableCounts, FixableCountsSerializer } from "./fixableCounts.js";
import { type OrgRef, OrgRefSerializer } from "./orgRef.js";
import { type ScanState, ScanStateSerializer } from "./scanState.js";
import {
  type VulnerabilityCounts,
  VulnerabilityCountsSerializer,
} from "./vulnerabilityCounts.js";
/** One digest's cross-workload posture, the `top_images`/`stale` row shape. */
export interface ImagePosture {
  counts: VulnerabilityCounts;
  digest: string;
  fixable: FixableCounts;
  imageRef: string;
  organizations: OrgRef[];
  scanState: ScanState;
  scannedAt?: Date | null | undefined;
  severityMax?: string | null | undefined;
  workloads: number;
}

/** Converts `ImagePosture` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImagePostureSerializer = {
  parse(json: any): ImagePosture {
    return {
      ...extraProperties(json, [
        "counts",
        "digest",
        "fixable",
        "image_ref",
        "organizations",
        "scan_state",
        "scanned_at",
        "severity_max",
        "workloads",
      ]),
      counts: VulnerabilityCountsSerializer.parse(json["counts"]),
      digest: json["digest"],
      fixable: FixableCountsSerializer.parse(json["fixable"]),
      imageRef: json["image_ref"],
      organizations: json["organizations"].map((item: any) =>
        OrgRefSerializer.parse(item)
      ),
      scanState: ScanStateSerializer.parse(json["scan_state"]),
      scannedAt:
        json["scanned_at"] != null
          ? parseDateTime(json["scanned_at"])
          : json["scanned_at"],
      severityMax: json["severity_max"],
      workloads: json["workloads"],
    };
  },

  serialize(value: ImagePosture): any {
    return {
      ...extraProperties(value, [
        "counts",
        "digest",
        "fixable",
        "imageRef",
        "organizations",
        "scanState",
        "scannedAt",
        "severityMax",
        "workloads",
      ]),
      counts: VulnerabilityCountsSerializer.serialize(value.counts),
      digest: value.digest,
      fixable: FixableCountsSerializer.serialize(value.fixable),
      image_ref: value.imageRef,
      organizations: value.organizations.map((item: any) =>
        OrgRefSerializer.serialize(item)
      ),
      scan_state: ScanStateSerializer.serialize(value.scanState),
      scanned_at: value.scannedAt,
      severity_max: value.severityMax,
      workloads: value.workloads,
    };
  },
};
