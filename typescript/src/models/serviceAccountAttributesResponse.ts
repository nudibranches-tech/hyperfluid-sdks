// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** The attributes an account holds, in `namespace::value` form. */
export interface ServiceAccountAttributesResponse {
  attributes: string[];
}

/** Converts `ServiceAccountAttributesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountAttributesResponseSerializer = {
  parse(json: any, path = "$"): ServiceAccountAttributesResponse {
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

  serialize(value: ServiceAccountAttributesResponse): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
