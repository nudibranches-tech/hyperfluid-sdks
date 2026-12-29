// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface CodeCommandOutput {
  /** Where the next read starts. */
  cursor: number;
  /** What the command printed, standard output and errors together. */
  output: string;
  /**
   * More was printed than one read returns: `output` is its last 64 KiB, and
   * does not follow the previous read.
   */
  skipped: boolean;
}

/** Converts `CodeCommandOutput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeCommandOutputSerializer = {
  parse(json: any, path = "$"): CodeCommandOutput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cursor", "output", "skipped"]),
      cursor: decodeInteger(json["cursor"], path, "cursor"),
      output: decodeString(json["output"], path, "output"),
      skipped: decodeBoolean(json["skipped"], path, "skipped"),
    };
  },

  serialize(value: CodeCommandOutput): any {
    return {
      ...extraProperties(value, ["cursor", "output", "skipped"]),
      cursor: value.cursor,
      output: value.output,
      skipped: value.skipped,
    };
  },
};
