// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Response containing a list of user attributes. */
export interface ListUserAttributesResponse {
  /** List of attributes in `namespace::value` format. */
  attributes: string[];
}

/** Converts `ListUserAttributesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListUserAttributesResponseSerializer = {
  parse(json: any, path = "$"): ListUserAttributesResponse {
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

  serialize(value: ListUserAttributesResponse): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
