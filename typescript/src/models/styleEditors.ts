// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The team that edits the Style besides the catalog admins. */
export interface StyleEditors {
  groupId?: string | null | undefined;
  groupName?: string | null | undefined;
}

/** Converts `StyleEditors` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleEditorsSerializer = {
  parse(json: any, path = "$"): StyleEditors {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_id", "group_name"]),
      groupId:
        json["group_id"] != null
          ? decodeString(json["group_id"], path, "group_id")
          : json["group_id"],
      groupName:
        json["group_name"] != null
          ? decodeString(json["group_name"], path, "group_name")
          : json["group_name"],
    };
  },

  serialize(value: StyleEditors): any {
    return {
      ...extraProperties(value, ["groupId", "groupName"]),
      group_id: value.groupId,
      group_name: value.groupName,
    };
  },
};
