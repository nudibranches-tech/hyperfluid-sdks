// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An organization harbor, as an environment shows it. */
export interface EnvironmentHarbor {
  id: string;
  name: string;
  slug: string;
}

/** Converts `EnvironmentHarbor` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentHarborSerializer = {
  parse(json: any, path = "$"): EnvironmentHarbor {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name", "slug"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: EnvironmentHarbor): any {
    return {
      ...extraProperties(value, ["id", "name", "slug"]),
      id: value.id,
      name: value.name,
      slug: value.slug,
    };
  },
};
