// this file is @generated
import { extraProperties } from "../json.js";
/** Response containing a list of user attributes. */
export interface ListUserAttributesResponse {
  /** List of attributes in `namespace::value` format. */
  attributes: string[];
}

/** Converts `ListUserAttributesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListUserAttributesResponseSerializer = {
  parse(json: any): ListUserAttributesResponse {
    return {
      ...extraProperties(json, ["attributes"]),
      attributes: json["attributes"],
    };
  },

  serialize(value: ListUserAttributesResponse): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
