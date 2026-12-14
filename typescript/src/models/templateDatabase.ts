// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface TemplateDatabase {
  /** "SQLite". */
  engine: string;
  /** "app.db". */
  name: string;
}

/** Converts `TemplateDatabase` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateDatabaseSerializer = {
  parse(json: any, path = "$"): TemplateDatabase {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["engine", "name"]),
      engine: decodeString(json["engine"], path, "engine"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: TemplateDatabase): any {
    return {
      ...extraProperties(value, ["engine", "name"]),
      engine: value.engine,
      name: value.name,
    };
  },
};
