// this file is @generated
import { extraProperties } from "../json.js";
/** Per-org (or platform/unattributed bucket) aggregate posture tile. */
export interface OrgPosture {
  bestRiskTier: number;
  critical: number;
  exposedWithCritical: number;
  fixable: number;
  high: number;
  images: number;
  name?: string | null | undefined;
  noPolicy: number;
  organizationId?: string | null | undefined;
  /**
   * `true` for the platform bucket, `false` for unattributed, `None` for a
   * real organization.
   */
  platform?: boolean | null | undefined;
  slug?: string | null | undefined;
  staleScans: number;
  workloads: number;
}

/** Converts `OrgPosture` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgPostureSerializer = {
  parse(json: any): OrgPosture {
    return {
      ...extraProperties(json, [
        "best_risk_tier",
        "critical",
        "exposed_with_critical",
        "fixable",
        "high",
        "images",
        "name",
        "no_policy",
        "organization_id",
        "platform",
        "slug",
        "stale_scans",
        "workloads",
      ]),
      bestRiskTier: json["best_risk_tier"],
      critical: json["critical"],
      exposedWithCritical: json["exposed_with_critical"],
      fixable: json["fixable"],
      high: json["high"],
      images: json["images"],
      name: json["name"],
      noPolicy: json["no_policy"],
      organizationId: json["organization_id"],
      platform: json["platform"],
      slug: json["slug"],
      staleScans: json["stale_scans"],
      workloads: json["workloads"],
    };
  },

  serialize(value: OrgPosture): any {
    return {
      ...extraProperties(value, [
        "bestRiskTier",
        "critical",
        "exposedWithCritical",
        "fixable",
        "high",
        "images",
        "name",
        "noPolicy",
        "organizationId",
        "platform",
        "slug",
        "staleScans",
        "workloads",
      ]),
      best_risk_tier: value.bestRiskTier,
      critical: value.critical,
      exposed_with_critical: value.exposedWithCritical,
      fixable: value.fixable,
      high: value.high,
      images: value.images,
      name: value.name,
      no_policy: value.noPolicy,
      organization_id: value.organizationId,
      platform: value.platform,
      slug: value.slug,
      stale_scans: value.staleScans,
      workloads: value.workloads,
    };
  },
};
