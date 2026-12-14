// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ItemEdit, ItemEditSerializer } from "./itemEdit.js";
/** Edits of the Spec, into a draft. */
export interface SpecEditRequest {
  /**
   * The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the
   * first edit.
   */
  changeId?: string | null | undefined;
  edits: ItemEdit[];
  /** Start a new draft for these edits ("New change"). */
  newChange?: boolean | undefined;
}

/** Converts `SpecEditRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpecEditRequestSerializer = {
  parse(json: any, path = "$"): SpecEditRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change_id", "edits", "new_change"]),
      changeId:
        json["change_id"] != null
          ? decodeString(json["change_id"], path, "change_id")
          : json["change_id"],
      edits: decodeList(json["edits"], path, "edits", (item: any, p: string, i: number) =>
        ItemEditSerializer.parse(item, decodePath(p, i))
      ),
      newChange:
        json["new_change"] != null
          ? decodeBoolean(json["new_change"], path, "new_change")
          : undefined,
    };
  },

  serialize(value: SpecEditRequest): any {
    return {
      ...extraProperties(value, ["changeId", "edits", "newChange"]),
      change_id: value.changeId,
      edits: value.edits.map((item: any) => ItemEditSerializer.serialize(item)),
      new_change: value.newChange,
    };
  },
};
