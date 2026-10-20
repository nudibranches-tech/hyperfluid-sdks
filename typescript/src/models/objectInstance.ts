// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One resolved row of an object type's backing table, keyed by property
 * `api_name` (not physical column) so the shape matches the semantic model.
 */
export interface ObjectInstance {
  /**
   * Value of the primary-key column for this row — the handle used to fetch
   * this instance or traverse a link from it.
   */
  primaryKey: unknown;
  /** `property api_name -> value` for every source-column-mapped property. */
  properties: unknown;
  /**
   * The `is_title` property's value when the object type designates one — a
   * human label for the instance (e.g. a patient's name).
   */
  title?: string | null | undefined;
}

/** Converts `ObjectInstance` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectInstanceSerializer = {
  parse(json: any, path = "$"): ObjectInstance {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["primary_key", "properties", "title"]),
      primaryKey: json["primary_key"],
      properties: json["properties"],
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: ObjectInstance): any {
    return {
      ...extraProperties(value, ["primaryKey", "properties", "title"]),
      primary_key: value.primaryKey,
      properties: value.properties,
      title: value.title,
    };
  },
};
