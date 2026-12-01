// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface PersonView {
  display: string;
  email: string;
  userId: string;
}

/** Converts `PersonView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersonViewSerializer = {
  parse(json: any, path = "$"): PersonView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display", "email", "user_id"]),
      display: decodeString(json["display"], path, "display"),
      email: decodeString(json["email"], path, "email"),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: PersonView): any {
    return {
      ...extraProperties(value, ["display", "email", "userId"]),
      display: value.display,
      email: value.email,
      user_id: value.userId,
    };
  },
};
