// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CodeChange {
  fileName: string;
  fixedCode: string;
}

/** Converts `CodeChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeChangeSerializer = {
  parse(json: any, path = "$"): CodeChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["file_name", "fixed_code"]),
      fileName: decodeString(json["file_name"], path, "file_name"),
      fixedCode: decodeString(json["fixed_code"], path, "fixed_code"),
    };
  },

  serialize(value: CodeChange): any {
    return {
      ...extraProperties(value, ["fileName", "fixedCode"]),
      file_name: value.fileName,
      fixed_code: value.fixedCode,
    };
  },
};
