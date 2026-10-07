// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateHarborCrdRequestBody {
  name: string;
  slug: string;
}

/** Converts `CreateHarborCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateHarborCrdRequestBodySerializer = {
  parse(json: any): CreateHarborCrdRequestBody {
    return {
      ...extraProperties(json, ["name", "slug"]),
      name: json["name"],
      slug: json["slug"],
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
