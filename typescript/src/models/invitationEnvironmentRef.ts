// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The environment of an assignment, with what the editor needs to show it. */
export interface InvitationEnvironmentRef {
  id: string;
  name: string;
  slug: string;
}

/** Converts `InvitationEnvironmentRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationEnvironmentRefSerializer = {
  parse(json: any, path = "$"): InvitationEnvironmentRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "name", "slug"]),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: InvitationEnvironmentRef): any {
    return {
      ...extraProperties(value, ["id", "name", "slug"]),
      id: value.id,
      name: value.name,
      slug: value.slug,
    };
  },
};
