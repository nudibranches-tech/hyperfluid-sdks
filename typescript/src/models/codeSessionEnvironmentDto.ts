// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The environment a listed session lives in. */
export interface CodeSessionEnvironmentDto {
  id: string;
  name: string;
  slug: string;
}

/** Converts `CodeSessionEnvironmentDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionEnvironmentDtoSerializer = {
  parse(json: any, path = "$"): CodeSessionEnvironmentDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name", "slug"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: CodeSessionEnvironmentDto): any {
    return {
      ...extraProperties(value, ["id", "name", "slug"]),
      id: value.id,
      name: value.name,
      slug: value.slug,
    };
  },
};
