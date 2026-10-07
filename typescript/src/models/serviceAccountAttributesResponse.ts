// this file is @generated
import { extraProperties } from "../json.js";
/** The attributes an account holds, in `namespace::value` form. */
export interface ServiceAccountAttributesResponse {
  attributes: string[];
}

/** Converts `ServiceAccountAttributesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountAttributesResponseSerializer = {
  parse(json: any): ServiceAccountAttributesResponse {
    return {
      ...extraProperties(json, ["attributes"]),
      attributes: json["attributes"],
    };
  },

  serialize(value: ServiceAccountAttributesResponse): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
