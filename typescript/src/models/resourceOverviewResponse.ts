// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One line of the org overview: the total across the organization plus the
 * slugs of the harbors that hold at least one. `harbors` is empty and
 * `is_org_wide` is `true` for resources that are not harbor-scoped (pipelines,
 * dashboards, model servings) — their list pages are org-wide, so the home
 * card links into the currently selected harbor.
 */
export interface ResourceOverviewResponse {
  /** Total across the organization. */
  count: number;
  /** Distinct slugs of the harbors holding at least one (empty when org-wide). */
  harbors: string[];
  /** `true` for org-wide resources with no harbor association. */
  isOrgWide: boolean;
}

/** Converts `ResourceOverviewResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceOverviewResponseSerializer = {
  parse(json: any): ResourceOverviewResponse {
    return {
      ...extraProperties(json, ["count", "harbors", "is_org_wide"]),
      count: json["count"],
      harbors: json["harbors"],
      isOrgWide: json["is_org_wide"],
    };
  },

  serialize(value: ResourceOverviewResponse): any {
    return {
      ...extraProperties(value, ["count", "harbors", "isOrgWide"]),
      count: value.count,
      harbors: value.harbors,
      is_org_wide: value.isOrgWide,
    };
  },
};
