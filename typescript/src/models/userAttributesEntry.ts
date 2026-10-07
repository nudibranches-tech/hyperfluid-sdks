// this file is @generated
import { extraProperties } from "../json.js";
/** Entry for a single user's attributes. */
export interface UserAttributesEntry {
  /** List of attributes in `namespace::value` format. */
  attributes: string[];
  /** User ID. */
  userId: string;
}

/** Converts `UserAttributesEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserAttributesEntrySerializer = {
  parse(json: any): UserAttributesEntry {
    return {
      ...extraProperties(json, ["attributes", "user_id"]),
      attributes: json["attributes"],
      userId: json["user_id"],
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
