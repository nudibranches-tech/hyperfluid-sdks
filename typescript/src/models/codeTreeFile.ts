// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A file of a listing. */
export interface CodeTreeFile {
  /** From the repository root. */
  path: string;
  size: number;
}

/** Converts `CodeTreeFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeTreeFileSerializer = {
  parse(json: any, path = "$"): CodeTreeFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path", "size"]),
      path: decodeString(json["path"], path, "path"),
      size: decodeInteger(json["size"], path, "size"),
    };
  },

  serialize(value: CodeTreeFile): any {
    return {
      ...extraProperties(value, ["path", "size"]),
      path: value.path,
      size: value.size,
    };
  },
};
