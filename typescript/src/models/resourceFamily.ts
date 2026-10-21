// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One node of the resource hierarchy: a family and the family it nests under. */
export interface ResourceFamily {
  /** Family key, e.g. `secret`, `data_dock`, `bucket`. */
  family: string;
  /**
   * The family this one nests under (ancestor grants cascade down), or `null`
   * for a root / org-scoped family.
   */
  parent?: string | null | undefined;
}

/** Converts `ResourceFamily` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceFamilySerializer = {
  parse(json: any, path = "$"): ResourceFamily {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["family", "parent"]),
      family: decodeString(json["family"], path, "family"),
      parent:
        json["parent"] != null
          ? decodeString(json["parent"], path, "parent")
          : json["parent"],
    };
  },

  serialize(value: ResourceFamily): any {
    return {
      ...extraProperties(value, ["family", "parent"]),
      family: value.family,
      parent: value.parent,
    };
  },
};
