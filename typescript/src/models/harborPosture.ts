// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Per-harbor posture rollup within one [`OrganizationWorkloadView`] — the
 * SAME field shape as [`OrgPosture`]'s scan-derived counts, scoped one level
 * narrower (harbor instead of org/platform/unattributed).
 */
export interface HarborPosture {
  critical: number;
  exposedWithCritical: number;
  fixable: number;
  harborId: string;
  harborSlug?: string | null | undefined;
  high: number;
  images: number;
  noPolicy: number;
  staleScans: number;
  workloads: number;
}

/** Converts `HarborPosture` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborPostureSerializer = {
  parse(json: any): HarborPosture {
    return {
      ...extraProperties(json, [
        "critical",
        "exposed_with_critical",
        "fixable",
        "harbor_id",
        "harbor_slug",
        "high",
        "images",
        "no_policy",
        "stale_scans",
        "workloads",
      ]),
      critical: json["critical"],
      exposedWithCritical: json["exposed_with_critical"],
      fixable: json["fixable"],
      harborId: json["harbor_id"],
      harborSlug: json["harbor_slug"],
      high: json["high"],
      images: json["images"],
      noPolicy: json["no_policy"],
      staleScans: json["stale_scans"],
      workloads: json["workloads"],
    };
  },

  serialize(value: HarborPosture): any {
    return {
      ...extraProperties(value, [
        "critical",
        "exposedWithCritical",
        "fixable",
        "harborId",
        "harborSlug",
        "high",
        "images",
        "noPolicy",
        "staleScans",
        "workloads",
      ]),
      critical: value.critical,
      exposed_with_critical: value.exposedWithCritical,
      fixable: value.fixable,
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      high: value.high,
      images: value.images,
      no_policy: value.noPolicy,
      stale_scans: value.staleScans,
      workloads: value.workloads,
    };
  },
};
