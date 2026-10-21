// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Entry for a single user's attributes. */
export interface UserAttributesEntry {
  /** List of attributes in `namespace::value` format. */
  attributes: string[];
  /** User ID. */
  userId: string;
}

/** Converts `UserAttributesEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserAttributesEntrySerializer = {
  parse(json: any, path = "$"): UserAttributesEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attributes", "user_id"]),
      attributes: decodeList(
        json["attributes"],
        path,
        "attributes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: UserAttributesEntry): any {
    return {
      ...extraProperties(value, ["attributes", "userId"]),
      attributes: value.attributes,
      user_id: value.userId,
    };
  },
};
