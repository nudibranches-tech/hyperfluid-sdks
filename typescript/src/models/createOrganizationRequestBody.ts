// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateOrganizationRequestBody {
  name: string;
  quotaProfileSlug?: string | null | undefined;
  slug: string;
}

/** Converts `CreateOrganizationRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateOrganizationRequestBodySerializer = {
  parse(json: any, path = "$"): CreateOrganizationRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "quota_profile_slug", "slug"]),
      name: decodeString(json["name"], path, "name"),
      quotaProfileSlug:
        json["quota_profile_slug"] != null
          ? decodeString(json["quota_profile_slug"], path, "quota_profile_slug")
          : json["quota_profile_slug"],
      slug: decodeString(json["slug"], path, "slug"),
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
