// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Request to add a single attribute to a user. */
export interface AddUserAttributeRequest {
  /**
   * Attribute in `namespace::value` format.
   * Example: `"region::occitanie"`
   */
  attribute: string;
}

/** Converts `AddUserAttributeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddUserAttributeRequestSerializer = {
  parse(json: any, path = "$"): AddUserAttributeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attribute"]),
      attribute: decodeString(json["attribute"], path, "attribute"),
    };
  },

  serialize(value: AddUserAttributeRequest): any {
    return {
      ...extraProperties(value, ["attribute"]),
      attribute: value.attribute,
    };
  },
};
