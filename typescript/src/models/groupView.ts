// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface GroupView {
  addedBy?: string | null | undefined;
  byPlatform: boolean;
  id: string;
  name: string;
}

/** Converts `GroupView` values from (`parse`) and to (`serialize`) their JSON form. */
export const GroupViewSerializer = {
  parse(json: any, path = "$"): GroupView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["added_by", "by_platform", "id", "name"]),
      addedBy:
        json["added_by"] != null
          ? decodeString(json["added_by"], path, "added_by")
          : json["added_by"],
      byPlatform: decodeBoolean(json["by_platform"], path, "by_platform"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: GroupView): any {
    return {
      ...extraProperties(value, ["addedBy", "byPlatform", "id", "name"]),
      added_by: value.addedBy,
      by_platform: value.byPlatform,
      id: value.id,
      name: value.name,
    };
  },
};
