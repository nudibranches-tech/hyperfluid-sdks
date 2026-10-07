// this file is @generated
import { extraProperties } from "../json.js";
/** Replaces the account's whole attribute set. */
export interface SetServiceAccountAttributesRequest {
  /**
   * Attributes in `namespace::value` format.
   * Example: `["region::occitanie", "department::sales"]`
   */
  attributes: string[];
}

/** Converts `SetServiceAccountAttributesRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetServiceAccountAttributesRequestSerializer = {
  parse(json: any): SetServiceAccountAttributesRequest {
    return {
      ...extraProperties(json, ["attributes"]),
      attributes: json["attributes"],
    };
  },

  serialize(value: SetServiceAccountAttributesRequest): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
