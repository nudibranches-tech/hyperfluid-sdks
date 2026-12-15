// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface OrganizationCreate {
  domains?: string[] | undefined;
  name: string;
  slug: string;
}

/** Converts `OrganizationCreate` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationCreateSerializer = {
  parse(json: any, path = "$"): OrganizationCreate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["domains", "name", "slug"]),
      domains:
        json["domains"] != null
          ? decodeList(
              json["domains"],
              path,
              "domains",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: OrganizationCreate): any {
    return {
      ...extraProperties(value, ["domains", "name", "slug"]),
      domains: value.domains,
      name: value.name,
      slug: value.slug,
    };
  },
};
