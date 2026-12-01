// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface CodeFileEntry {
  /** Ignored by the repository's `.gitignore`. */
  ignored: boolean;
  isDir: boolean;
  name: string;
  path: string;
}

/** Converts `CodeFileEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeFileEntrySerializer = {
  parse(json: any, path = "$"): CodeFileEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ignored", "is_dir", "name", "path"]),
      ignored: decodeBoolean(json["ignored"], path, "ignored"),
      isDir: decodeBoolean(json["is_dir"], path, "is_dir"),
      name: decodeString(json["name"], path, "name"),
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: CodeFileEntry): any {
    return {
      ...extraProperties(value, ["ignored", "isDir", "name", "path"]),
      ignored: value.ignored,
      is_dir: value.isDir,
      name: value.name,
      path: value.path,
    };
  },
};
