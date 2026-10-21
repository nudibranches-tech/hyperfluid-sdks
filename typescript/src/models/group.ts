// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A named, org-scoped collection of principals. Binding an access level to a
 * group (a [`Grant`] with `principal_type = "group"` and `principal_id` = this
 * id) applies that access to every member, resolved through the OPA projection.
 */
export interface Group {
  description?: string | null | undefined;
  id: string;
  /**
   * Number of principals (users + service accounts) in the group. Computed by
   * every group-returning query via a correlated count, so it is always
   * populated — a query that omits it fails loudly in `FromRow` rather than
   * silently reporting 0.
   */
  memberCount: number;
  name: string;
  organizationId: string;
}

/** Converts `Group` values from (`parse`) and to (`serialize`) their JSON form. */
export const GroupSerializer = {
  parse(json: any, path = "$"): Group {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "id",
        "member_count",
        "name",
        "organization_id",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      memberCount: decodeInteger(json["member_count"], path, "member_count"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
    };
  },

  serialize(value: Group): any {
    return {
      ...extraProperties(value, [
        "description",
        "id",
        "memberCount",
        "name",
        "organizationId",
      ]),
      description: value.description,
      id: value.id,
      member_count: value.memberCount,
      name: value.name,
      organization_id: value.organizationId,
    };
  },
};
