// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An environment a member may find by name. */
export interface EnvironmentDirectoryEntry {
  name: string;
  slug: string;
}

/** Converts `EnvironmentDirectoryEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentDirectoryEntrySerializer = {
  parse(json: any, path = "$"): EnvironmentDirectoryEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "slug"]),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: EnvironmentDirectoryEntry): any {
    return {
      ...extraProperties(value, ["name", "slug"]),
      name: value.name,
      slug: value.slug,
    };
  },
};
