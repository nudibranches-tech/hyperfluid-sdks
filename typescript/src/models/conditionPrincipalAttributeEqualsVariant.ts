// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): ConditionPrincipalAttributeEqualsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "kind", "value"]),
      key: decodeString(json["key"], path, "key"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "principal_attribute_equals")
          : "principal_attribute_equals",
      value: decodeString(json["value"], path, "value"),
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
