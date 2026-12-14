// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface AccessEntry {
  /** `read`, `create`, `update` or a transition of the entity. */
  actions: string[];
  entity: string;
  id: string;
  role: string;
}

/** Converts `AccessEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessEntrySerializer = {
  parse(json: any, path = "$"): AccessEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actions", "entity", "id", "role"]),
      actions: decodeList(
        json["actions"],
        path,
        "actions",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      entity: decodeString(json["entity"], path, "entity"),
      id: decodeString(json["id"], path, "id"),
      role: decodeString(json["role"], path, "role"),
    };
  },

  serialize(value: AccessEntry): any {
    return {
      ...extraProperties(value, ["actions", "entity", "id", "role"]),
      actions: value.actions,
      entity: value.entity,
      id: value.id,
      role: value.role,
    };
  },
};
