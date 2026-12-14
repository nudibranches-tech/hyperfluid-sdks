// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface GeneratedFile {
  content: string;
  path: string;
}

/** Converts `GeneratedFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const GeneratedFileSerializer = {
  parse(json: any, path = "$"): GeneratedFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "path"]),
      content: decodeString(json["content"], path, "content"),
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: GeneratedFile): any {
    return {
      ...extraProperties(value, ["content", "path"]),
      content: value.content,
      path: value.path,
    };
  },
};
