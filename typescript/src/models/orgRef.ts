// this file is @generated
import { extraProperties } from "../json.js";

export interface OrgRef {
  organizationId: string;
  slug?: string | null | undefined;
}

/** Converts `OrgRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgRefSerializer = {
  parse(json: any): OrgRef {
    return {
      ...extraProperties(json, ["organization_id", "slug"]),
      organizationId: json["organization_id"],
      slug: json["slug"],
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
