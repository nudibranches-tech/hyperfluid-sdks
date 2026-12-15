// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A Role as its chip names it. */
export interface DesignRole {
  id: string;
  name: string;
}

/** Converts `DesignRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignRoleSerializer = {
  parse(json: any, path = "$"): DesignRole {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: DesignRole): any {
    return {
      ...extraProperties(value, ["id", "name"]),
      id: value.id,
      name: value.name,
    };
  },
};
