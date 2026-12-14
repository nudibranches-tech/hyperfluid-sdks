// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A stretch of `main` no applied Change carried: `(from, to]`. */
export interface CommitRange {
  from: string;
  to: string;
}

/** Converts `CommitRange` values from (`parse`) and to (`serialize`) their JSON form. */
export const CommitRangeSerializer = {
  parse(json: any, path = "$"): CommitRange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "to"]),
      from: decodeString(json["from"], path, "from"),
      to: decodeString(json["to"], path, "to"),
    };
  },

  serialize(value: CommitRange): any {
    return {
      ...extraProperties(value, ["from", "to"]),
      from: value.from,
      to: value.to,
    };
  },
};
