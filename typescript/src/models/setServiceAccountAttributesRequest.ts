// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): SetServiceAccountAttributesRequest {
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

  serialize(value: SetServiceAccountAttributesRequest): any {
    return {
      ...extraProperties(value, ["attributes"]),
      attributes: value.attributes,
    };
  },
};
