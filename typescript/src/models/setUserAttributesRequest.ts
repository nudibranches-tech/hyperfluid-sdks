// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): SetUserAttributesRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attributes"]),
      attributes: decodeList(
        json["attributes"],
        path,
        "attributes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: SetUserAttributesRequest): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
