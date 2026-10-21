// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface OrgRef {
  organizationId: string;
  slug?: string | null | undefined;
}

/** Converts `OrgRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgRefSerializer = {
  parse(json: any, path = "$"): OrgRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_id", "slug"]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
    };
  },

  serialize(value: OrgRef): any {
    return {
      ...extraProperties(value, ["organizationId", "slug"]),
      organization_id: value.organizationId,
      slug: value.slug,
    };
  },
};
