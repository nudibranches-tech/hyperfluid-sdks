// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type FieldKind, FieldKindSerializer } from "./fieldKind.js";
/**
 * A column of the file: its header as written, the id a field would take, and the kind of value
 * it holds.
 */
export interface FileColumn {
  /** snake_case, unique in the file: what a field of the app would be named. */
  id: string;
  kind: FieldKind;
  /** The header as it reads in the file. */
  label: string;
}

/** Converts `FileColumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileColumnSerializer = {
  parse(json: any, path = "$"): FileColumn {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "label"]),
      id: decodeString(json["id"], path, "id"),
      kind: FieldKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      label: decodeString(json["label"], path, "label"),
    };
  },

  serialize(value: FileColumn): any {
    return {
      ...extraProperties(value, ["id", "kind", "label"]),
      id: value.id,
      kind: FieldKindSerializer.serialize(value.kind),
      label: value.label,
    };
  },
};
