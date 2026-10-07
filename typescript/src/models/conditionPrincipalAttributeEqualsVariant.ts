// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Applies only if the principal carries attribute `key` with `value` among
 * its values. Sourced from the identity: curated claims (`email`,
 * `email_domain`, `client_id`) and the user's per-org RLS attributes
 * (`namespace::value`, grouped by namespace — e.g. `region == "occitanie"`).
 */
export interface ConditionPrincipalAttributeEqualsVariant {
  key: string;
  kind: "principal_attribute_equals";
  value: string;
}

/** Converts `ConditionPrincipalAttributeEqualsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConditionPrincipalAttributeEqualsVariantSerializer = {
  parse(json: any): ConditionPrincipalAttributeEqualsVariant {
    return {
      ...extraProperties(json, ["key", "kind", "value"]),
      key: json["key"],
      kind: json["kind"] ?? "principal_attribute_equals",
      value: json["value"],
    };
  },

  serialize(value: ConditionPrincipalAttributeEqualsVariant): any {
    return {
      ...extraProperties(value, ["key", "kind", "value"]),
      key: value.key,
      kind: value.kind ?? "principal_attribute_equals",
      value: value.value,
    };
  },
};
