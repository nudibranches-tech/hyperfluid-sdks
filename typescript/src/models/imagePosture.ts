// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  scanState: ScanState | (string & {});
  scannedAt?: Date | null | undefined;
  severityMax?: string | null | undefined;
  workloads: number;
}

/** Converts `ImagePosture` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImagePostureSerializer = {
  parse(json: any, path = "$"): ImagePosture {
    decodeObject(json, path);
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
      counts: VulnerabilityCountsSerializer.parse(
        json["counts"],
        decodePath(path, "counts")
      ),
      digest: decodeString(json["digest"], path, "digest"),
      fixable: FixableCountsSerializer.parse(
        json["fixable"],
        decodePath(path, "fixable")
      ),
      imageRef: decodeString(json["image_ref"], path, "image_ref"),
      organizations: decodeList(
        json["organizations"],
        path,
        "organizations",
        (item: any, p: string, i: number) =>
          OrgRefSerializer.parse(item, decodePath(p, i))
      ),
      scanState: ScanStateSerializer.parse(
        json["scan_state"],
        decodePath(path, "scan_state")
      ),
      scannedAt:
        json["scanned_at"] != null
          ? decodeDateTime(json["scanned_at"], path, "scanned_at")
          : json["scanned_at"],
      severityMax:
        json["severity_max"] != null
          ? decodeString(json["severity_max"], path, "severity_max")
          : json["severity_max"],
      workloads: decodeInteger(json["workloads"], path, "workloads"),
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
