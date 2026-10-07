// this file is @generated
import { extraProperties } from "../json.js";
/** One attribute to add. */
export interface AddServiceAccountAttributeRequest {
  /** Attribute in `namespace::value` format, e.g. `region::occitanie`. */
  attribute: string;
}

/** Converts `AddServiceAccountAttributeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddServiceAccountAttributeRequestSerializer = {
  parse(json: any): AddServiceAccountAttributeRequest {
    return {
      ...extraProperties(json, ["attribute"]),
      attribute: json["attribute"],
    };
  },

  serialize(value: AddServiceAccountAttributeRequest): any {
    return {
      ...extraProperties(value, ["attribute"]),
      attribute: value.attribute,
    };
  },
};
