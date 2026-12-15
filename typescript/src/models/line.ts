// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One line of the release notes, with the Change it comes from. */
export interface Line {
  author: string;
  changeId: string;
  /** `C-<n>`. */
  changeNumber: number;
  /**
   * The Spec item the line is about (`<feature>/<kind>/<id>`); absent on a line that names no
   * item (a Withdrawn Change, a note for users).
   */
  itemKey?: string | null | undefined;
  text: string;
}

/** Converts `Line` values from (`parse`) and to (`serialize`) their JSON form. */
export const LineSerializer = {
  parse(json: any, path = "$"): Line {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "author",
        "change_id",
        "change_number",
        "item_key",
        "text",
      ]),
      author: decodeString(json["author"], path, "author"),
      changeId: decodeString(json["change_id"], path, "change_id"),
      changeNumber: decodeInteger(json["change_number"], path, "change_number"),
      itemKey:
        json["item_key"] != null
          ? decodeString(json["item_key"], path, "item_key")
          : json["item_key"],
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: Line): any {
    return {
      ...extraProperties(value, [
        "author",
        "changeId",
        "changeNumber",
        "itemKey",
        "text",
      ]),
      author: value.author,
      change_id: value.changeId,
      change_number: value.changeNumber,
      item_key: value.itemKey,
      text: value.text,
    };
  },
};
