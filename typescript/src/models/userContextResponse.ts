// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/** Response for user context. */
export interface UserContextResponse {
  /** Maps attribute names to the provider name that supplied them. */
  attributeSources: { [key: string]: string };
  attributes: unknown;
  userId: string;
}

/** Converts `UserContextResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserContextResponseSerializer = {
  parse(json: any, path = "$"): UserContextResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attribute_sources", "attributes", "user_id"]),
      attributeSources: decodeMap(
        json["attribute_sources"],
        path,
        "attribute_sources",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      attributes: json["attributes"],
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: UserContextResponse): any {
    return {
      ...extraProperties(value, ["attributeSources", "attributes", "userId"]),
      attribute_sources: value.attributeSources,
      attributes: value.attributes,
      user_id: value.userId,
    };
  },
};
