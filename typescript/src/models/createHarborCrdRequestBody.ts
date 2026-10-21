// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateHarborCrdRequestBody {
  name: string;
  slug: string;
}

/** Converts `CreateHarborCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateHarborCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateHarborCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "slug"]),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: CreateHarborCrdRequestBody): any {
    return {
      ...extraProperties(value, ["name", "slug"]),
      name: value.name,
      slug: value.slug,
    };
  },
};
