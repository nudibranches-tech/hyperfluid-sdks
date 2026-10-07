// this file is @generated
import { extraProperties } from "../json.js";
/** Request to set all attributes for a user (replaces existing). */
export interface SetUserAttributesRequest {
  /**
   * List of attributes in `namespace::value` format.
   * Example: `["region::occitanie", "department::sales"]`
   *
   * Repeats are collapsed, so the limit applies to distinct attributes. The
   * namespaces `role`, `email`, `email_domain` and `client_id` are reserved —
   * the authorization bundles derive keys of those names from the principal's
   * own identity and roles, so an attribute using one is refused.
   */
  attributes: string[];
}

/** Converts `SetUserAttributesRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetUserAttributesRequestSerializer = {
  parse(json: any): SetUserAttributesRequest {
    return {
      ...extraProperties(json, ["attributes"]),
      attributes: json["attributes"],
    };
  },

  serialize(value: SetUserAttributesRequest): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
