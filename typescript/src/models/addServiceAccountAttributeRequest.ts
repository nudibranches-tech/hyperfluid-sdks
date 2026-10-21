// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One attribute to add. */
export interface AddServiceAccountAttributeRequest {
  /** Attribute in `namespace::value` format, e.g. `region::occitanie`. */
  attribute: string;
}

/** Converts `AddServiceAccountAttributeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddServiceAccountAttributeRequestSerializer = {
  parse(json: any, path = "$"): AddServiceAccountAttributeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attribute"]),
      attribute: decodeString(json["attribute"], path, "attribute"),
    };
  },

  serialize(value: AddServiceAccountAttributeRequest): any {
    return {
      ...extraProperties(value, ["attribute"]),
      attribute: value.attribute,
    };
  },
};
