// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): OrganizationPolicy {
    decodeObject(json, path);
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
      action: decodeString(json["action"], path, "action"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requirements: decodeList(
        json["requirements"],
        path,
        "requirements",
        (item: any, p: string, i: number) =>
          ConditionSerializer.parse(item, decodePath(p, i))
      ),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      resourceType: decodeString(json["resource_type"], path, "resource_type"),
      resourceUuid:
        json["resource_uuid"] != null
          ? decodeString(json["resource_uuid"], path, "resource_uuid")
          : json["resource_uuid"],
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
