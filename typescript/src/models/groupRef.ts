// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The group an access is held through. */
export interface GroupRef {
  id: string;
  name?: string | null | undefined;
}

/** Converts `GroupRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const GroupRefSerializer = {
  parse(json: any, path = "$"): GroupRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name"]),
      id: decodeString(json["id"], path, "id"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
    };
  },

  serialize(value: GroupRef): any {
    return {
      ...extraProperties(value, ["id", "name"]),
      id: value.id,
      name: value.name,
    };
  },
};
