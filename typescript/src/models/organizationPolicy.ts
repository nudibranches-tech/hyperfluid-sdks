// this file is @generated
import { extraProperties } from "../json.js";
import { type Condition, ConditionSerializer } from "./condition.js";
/**
 * An org-global authorization guardrail (the restrictive counterpart to a
 * per-principal [`Grant`]). For any request matching `(action, resource)`,
 * access is denied unless every requirement holds — evaluated for *all*
 * principals, ANDed into the decision after the identity allow/deny pass.
 */
export interface OrganizationPolicy {
  /** Action pattern: exact (`secret:read`) or `<type>:*` wildcard (`secret:*`). */
  action: string;
  description?: string | null | undefined;
  id: string;
  organizationId: string;
  /** All must hold for access; otherwise the guardrail denies. */
  requirements: Condition[];
  /**
   * Resource id pattern within `resource_type` (exact / ancestor folder /
   * `*`-suffixed wildcard, e.g. `prod/asia/*`).
   */
  resourceId: string;
  resourceType: string;
  /**
   * Two-tier key — see `Grant::resource_uuid`. `Some` = attached (the
   * bucket-policy analogue, immune to slug-reuse snap-back); `None` = the
   * org-global SCP pattern.
   */
  resourceUuid?: string | null | undefined;
}

/** Converts `OrganizationPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationPolicySerializer = {
  parse(json: any): OrganizationPolicy {
    return {
      ...extraProperties(json, [
        "action",
        "description",
        "id",
        "organization_id",
        "requirements",
        "resource_id",
        "resource_type",
        "resource_uuid",
      ]),
      action: json["action"],
      description: json["description"],
      id: json["id"],
      organizationId: json["organization_id"],
      requirements: json["requirements"].map((item: any) =>
        ConditionSerializer.parse(item)
      ),
      resourceId: json["resource_id"],
      resourceType: json["resource_type"],
      resourceUuid: json["resource_uuid"],
    };
  },

  serialize(value: OrganizationPolicy): any {
    return {
      ...extraProperties(value, [
        "action",
        "description",
        "id",
        "organizationId",
        "requirements",
        "resourceId",
        "resourceType",
        "resourceUuid",
      ]),
      action: value.action,
      description: value.description,
      id: value.id,
      organization_id: value.organizationId,
      requirements: value.requirements.map((item: any) =>
        ConditionSerializer.serialize(item)
      ),
      resource_id: value.resourceId,
      resource_type: value.resourceType,
      resource_uuid: value.resourceUuid,
    };
  },
};
