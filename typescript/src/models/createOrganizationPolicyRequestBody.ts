// this file is @generated
import { extraProperties } from "../json.js";
import { type Condition, ConditionSerializer } from "./condition.js";

export interface CreateOrganizationPolicyRequestBody {
  /**
   * Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*`
   * wildcard (`secret:*`). The resource family is derived from its prefix.
   */
  action: string;
  description?: string | null | undefined;
  /**
   * Conditions that must ALL hold for access; otherwise the guardrail denies.
   * Keys include the principal's `role`, RLS attributes, and request context.
   */
  requirements?: Condition[] | undefined;
  /**
   * Resource id pattern within the family: exact, ancestor folder, or a
   * `*`-suffixed wildcard (e.g. `prod/asia/*`).
   */
  resourceId: string;
}

/** Converts `CreateOrganizationPolicyRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateOrganizationPolicyRequestBodySerializer = {
  parse(json: any): CreateOrganizationPolicyRequestBody {
    return {
      ...extraProperties(json, ["action", "description", "requirements", "resource_id"]),
      action: json["action"],
      description: json["description"],
      requirements:
        json["requirements"] != null
          ? json["requirements"].map((item: any) => ConditionSerializer.parse(item))
          : undefined,
      resourceId: json["resource_id"],
    };
  },

  serialize(value: CreateOrganizationPolicyRequestBody): any {
    return {
      ...extraProperties(value, ["action", "description", "requirements", "resourceId"]),
      action: value.action,
      description: value.description,
      requirements:
        value.requirements != null
          ? value.requirements.map((item: any) => ConditionSerializer.serialize(item))
          : undefined,
      resource_id: value.resourceId,
    };
  },
};
