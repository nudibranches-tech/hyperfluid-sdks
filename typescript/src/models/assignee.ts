// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type AssigneeKind, AssigneeKindSerializer } from "./assigneeKind.js";
import { type ProductRole, ProductRoleSerializer } from "./productRole.js";
/**
 * Who must act: a person, a team, a role (with the team that holds it), or the AI on behalf of a
 * person.
 */
export interface Assignee {
  /** The user or the group. */
  id?: string | null | undefined;
  kind: AssigneeKind | (string & {});
  /** The person the AI works for. */
  onBehalfOf?: string | null | undefined;
  role?: (ProductRole | (string & {})) | null | undefined;
}

/** Converts `Assignee` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssigneeSerializer = {
  parse(json: any, path = "$"): Assignee {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "on_behalf_of", "role"]),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind: AssigneeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      onBehalfOf:
        json["on_behalf_of"] != null
          ? decodeString(json["on_behalf_of"], path, "on_behalf_of")
          : json["on_behalf_of"],
      role:
        json["role"] != null
          ? ProductRoleSerializer.parse(json["role"], decodePath(path, "role"))
          : json["role"],
    };
  },

  serialize(value: Assignee): any {
    return {
      ...extraProperties(value, ["id", "kind", "onBehalfOf", "role"]),
      id: value.id,
      kind: AssigneeKindSerializer.serialize(value.kind),
      on_behalf_of: value.onBehalfOf,
      role: value.role != null ? ProductRoleSerializer.serialize(value.role) : value.role,
    };
  },
};
