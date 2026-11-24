// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface EvidenceItem {
  description: string;
  file: string;
  line: number;
}

/** Converts `EvidenceItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvidenceItemSerializer = {
  parse(json: any, path = "$"): EvidenceItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "file", "line"]),
      description: decodeString(json["description"], path, "description"),
      file: decodeString(json["file"], path, "file"),
      line: decodeInteger(json["line"], path, "line"),
    };
  },

  serialize(value: EvidenceItem): any {
    return {
      ...extraProperties(value, ["description", "file", "line"]),
      description: value.description,
      file: value.file,
      line: value.line,
    };
  },
};
