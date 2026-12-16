// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An environment (harbor) of the organization. */
export interface Environment {
  id: string;
  name: string;
  slug: string;
}

/** Converts `Environment` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentSerializer = {
  parse(json: any, path = "$"): Environment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name", "slug"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: Environment): any {
    return {
      ...extraProperties(value, ["id", "name", "slug"]),
      id: value.id,
      name: value.name,
      slug: value.slug,
    };
  },
};
