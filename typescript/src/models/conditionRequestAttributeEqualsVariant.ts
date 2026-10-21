// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): ConditionRequestAttributeEqualsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "kind", "value"]),
      key: decodeString(json["key"], path, "key"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "request_attribute_equals")
          : "request_attribute_equals",
      value: decodeString(json["value"], path, "value"),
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
