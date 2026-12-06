// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A member as a requester may be told of them: a name, never an address. */
export interface PersonRef {
  display: string;
  userId: string;
}

/** Converts `PersonRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersonRefSerializer = {
  parse(json: any, path = "$"): PersonRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display", "user_id"]),
      display: decodeString(json["display"], path, "display"),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: PersonRef): any {
    return {
      ...extraProperties(value, ["display", "userId"]),
      display: value.display,
      user_id: value.userId,
    };
  },
};
