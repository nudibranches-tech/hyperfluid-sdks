// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One environment. */
export interface MemberRoleScopeEnvironmentVariant {
  id: string;
  name: string;
  slug: string;
  type: "environment";
}

/** Converts `MemberRoleScopeEnvironmentVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRoleScopeEnvironmentVariantSerializer = {
  parse(json: any, path = "$"): MemberRoleScopeEnvironmentVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name", "slug", "type"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "environment")
          : "environment",
    };
  },

  serialize(value: MemberRoleScopeEnvironmentVariant): any {
    return {
      ...extraProperties(value, ["id", "name", "slug", "type"]),
      id: value.id,
      name: value.name,
      slug: value.slug,
      type: value.type ?? "environment",
    };
  },
};
