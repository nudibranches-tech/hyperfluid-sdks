// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ConditionPrincipalAttributeEqualsVariant,
  ConditionPrincipalAttributeEqualsVariantSerializer,
} from "./conditionPrincipalAttributeEqualsVariant.js";
import {
  type ConditionRequestAttributeEqualsVariant,
  ConditionRequestAttributeEqualsVariantSerializer,
} from "./conditionRequestAttributeEqualsVariant.js";

export interface ConditionPrincipalAttributeEquals
  extends ConditionPrincipalAttributeEqualsVariant {
  kind: "principal_attribute_equals";
}
export interface ConditionRequestAttributeEquals
  extends ConditionRequestAttributeEqualsVariant {
  kind: "request_attribute_equals";
}

/**
 * An optional predicate that gates whether a grant applies, evaluated at
 * decision time against the principal's attributes (ABAC) or the request
 * context derived from the call's payload.
 *
 * The tagged representation lets new context sources be added without
 * reshaping stored grants. Matching is membership-based: a key may carry
 * multiple values (a user holding `region::occitanie` and `region::paris`, or
 * a create request tagging several labels), and the condition holds when
 * `value` is among them.
 */
export type Condition =
  | ConditionPrincipalAttributeEquals
  | ConditionRequestAttributeEquals;

/** Converts `Condition` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConditionSerializer = {
  parse(json: any, path = "$"): Condition {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "principal_attribute_equals":
        return {
          ...ConditionPrincipalAttributeEqualsVariantSerializer.parse(json, path),
          kind: "principal_attribute_equals",
        };
      case "request_attribute_equals":
        return {
          ...ConditionRequestAttributeEqualsVariantSerializer.parse(json, path),
          kind: "request_attribute_equals",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: Condition): any {
    switch (value.kind) {
      case "principal_attribute_equals":
        return {
          ...ConditionPrincipalAttributeEqualsVariantSerializer.serialize(value),
          kind: "principal_attribute_equals",
        };
      case "request_attribute_equals":
        return {
          ...ConditionRequestAttributeEqualsVariantSerializer.serialize(value),
          kind: "request_attribute_equals",
        };
      default:
        return value;
    }
  },
};
