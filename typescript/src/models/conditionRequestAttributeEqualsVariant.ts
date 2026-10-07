// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Applies only if the request context carries attribute `key` with `value`
 * among its values — attributes projected from the call's own payload at
 * decision time (e.g. a secret's `secret_type`, or one of its `tag`s).
 */
export interface ConditionRequestAttributeEqualsVariant {
  key: string;
  kind: "request_attribute_equals";
  value: string;
}

/** Converts `ConditionRequestAttributeEqualsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConditionRequestAttributeEqualsVariantSerializer = {
  parse(json: any): ConditionRequestAttributeEqualsVariant {
    return {
      ...extraProperties(json, ["key", "kind", "value"]),
      key: json["key"],
      kind: json["kind"] ?? "request_attribute_equals",
      value: json["value"],
    };
  },

  serialize(value: ConditionRequestAttributeEqualsVariant): any {
    return {
      ...extraProperties(value, ["key", "kind", "value"]),
      key: value.key,
      kind: value.kind ?? "request_attribute_equals",
      value: value.value,
    };
  },
};
