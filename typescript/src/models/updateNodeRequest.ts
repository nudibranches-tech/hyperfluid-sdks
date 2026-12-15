// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** Absent fields stay as they are. */
export interface UpdateNodeRequest {
  clearSteward?: boolean | undefined;
  name?: string | null | undefined;
  ownerGroupId?: string | null | undefined;
  /** Moves a group or a product under this group. */
  parentId?: string | null | undefined;
  stewardGroupId?: string | null | undefined;
  /** Moves a group or a product to the root. */
  toRoot?: boolean | undefined;
}

/** Converts `UpdateNodeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateNodeRequestSerializer = {
  parse(json: any, path = "$"): UpdateNodeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clear_steward",
        "name",
        "owner_group_id",
        "parent_id",
        "steward_group_id",
        "to_root",
      ]),
      clearSteward:
        json["clear_steward"] != null
          ? decodeBoolean(json["clear_steward"], path, "clear_steward")
          : undefined,
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      ownerGroupId:
        json["owner_group_id"] != null
          ? decodeString(json["owner_group_id"], path, "owner_group_id")
          : json["owner_group_id"],
      parentId:
        json["parent_id"] != null
          ? decodeString(json["parent_id"], path, "parent_id")
          : json["parent_id"],
      stewardGroupId:
        json["steward_group_id"] != null
          ? decodeString(json["steward_group_id"], path, "steward_group_id")
          : json["steward_group_id"],
      toRoot:
        json["to_root"] != null
          ? decodeBoolean(json["to_root"], path, "to_root")
          : undefined,
    };
  },

  serialize(value: UpdateNodeRequest): any {
    return {
      ...extraProperties(value, [
        "clearSteward",
        "name",
        "ownerGroupId",
        "parentId",
        "stewardGroupId",
        "toRoot",
      ]),
      clear_steward: value.clearSteward,
      name: value.name,
      owner_group_id: value.ownerGroupId,
      parent_id: value.parentId,
      steward_group_id: value.stewardGroupId,
      to_root: value.toRoot,
    };
  },
};
