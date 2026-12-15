// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DiffLineKind, DiffLineKindSerializer } from "./diffLineKind.js";
/** One line of a diff, with its number on each side it is on. */
export interface DiffLine {
  kind: DiffLineKind | (string & {});
  newLine?: number | null | undefined;
  oldLine?: number | null | undefined;
  /** Without its line ending. */
  text: string;
}

/** Converts `DiffLine` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiffLineSerializer = {
  parse(json: any, path = "$"): DiffLine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "new_line", "old_line", "text"]),
      kind: DiffLineKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      newLine:
        json["new_line"] != null
          ? decodeInteger(json["new_line"], path, "new_line")
          : json["new_line"],
      oldLine:
        json["old_line"] != null
          ? decodeInteger(json["old_line"], path, "old_line")
          : json["old_line"],
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: DiffLine): any {
    return {
      ...extraProperties(value, ["kind", "newLine", "oldLine", "text"]),
      kind: DiffLineKindSerializer.serialize(value.kind),
      new_line: value.newLine,
      old_line: value.oldLine,
      text: value.text,
    };
  },
};
