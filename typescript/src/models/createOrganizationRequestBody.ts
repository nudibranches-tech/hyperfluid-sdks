// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateOrganizationRequestBody {
  name: string;
  quotaProfileSlug?: string | null | undefined;
  slug: string;
}

/** Converts `CreateOrganizationRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateOrganizationRequestBodySerializer = {
  parse(json: any): CreateOrganizationRequestBody {
    return {
      ...extraProperties(json, ["name", "quota_profile_slug", "slug"]),
      name: json["name"],
      quotaProfileSlug: json["quota_profile_slug"],
      slug: json["slug"],
    };
  },

  serialize(value: CreateOrganizationRequestBody): any {
    return {
      ...extraProperties(value, ["name", "quotaProfileSlug", "slug"]),
      name: value.name,
      quota_profile_slug: value.quotaProfileSlug,
      slug: value.slug,
    };
  },
};
