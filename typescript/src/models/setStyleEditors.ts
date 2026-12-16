// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface SetStyleEditors {
  groupId?: string | null | undefined;
  revision: number;
}

/** Converts `SetStyleEditors` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetStyleEditorsSerializer = {
  parse(json: any, path = "$"): SetStyleEditors {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_id", "revision"]),
      groupId:
        json["group_id"] != null
          ? decodeString(json["group_id"], path, "group_id")
          : json["group_id"],
      revision: decodeInteger(json["revision"], path, "revision"),
    };
  },

  serialize(value: SetStyleEditors): any {
    return {
      ...extraProperties(value, ["groupId", "revision"]),
      group_id: value.groupId,
      revision: value.revision,
    };
  },
};
