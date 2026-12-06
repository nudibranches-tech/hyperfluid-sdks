// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A member as an impact names them: a name, never an address. */
export interface PersonName {
  display: string;
  userId: string;
}

/** Converts `PersonName` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersonNameSerializer = {
  parse(json: any, path = "$"): PersonName {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display", "user_id"]),
      display: decodeString(json["display"], path, "display"),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: PersonName): any {
    return {
      ...extraProperties(value, ["display", "userId"]),
      display: value.display,
      user_id: value.userId,
    };
  },
};
