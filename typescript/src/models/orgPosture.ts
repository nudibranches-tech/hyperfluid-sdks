// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): OrgPosture {
    decodeObject(json, path);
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
      bestRiskTier: decodeInteger(json["best_risk_tier"], path, "best_risk_tier"),
      critical: decodeInteger(json["critical"], path, "critical"),
      exposedWithCritical: decodeInteger(
        json["exposed_with_critical"],
        path,
        "exposed_with_critical"
      ),
      fixable: decodeInteger(json["fixable"], path, "fixable"),
      high: decodeInteger(json["high"], path, "high"),
      images: decodeInteger(json["images"], path, "images"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      noPolicy: decodeInteger(json["no_policy"], path, "no_policy"),
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      platform:
        json["platform"] != null
          ? decodeBoolean(json["platform"], path, "platform")
          : json["platform"],
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
      staleScans: decodeInteger(json["stale_scans"], path, "stale_scans"),
      workloads: decodeInteger(json["workloads"], path, "workloads"),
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
