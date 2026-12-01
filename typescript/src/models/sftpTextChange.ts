// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A text field of an account (bucket, prefix), before and after a change. */
export interface SftpTextChange {
  current: string;
  previous: string;
}

/** Converts `SftpTextChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpTextChangeSerializer = {
  parse(json: any, path = "$"): SftpTextChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "previous"]),
      current: decodeString(json["current"], path, "current"),
      previous: decodeString(json["previous"], path, "previous"),
    };
  },

  serialize(value: SftpTextChange): any {
    return {
      ...extraProperties(value, ["current", "previous"]),
      current: value.current,
      previous: value.previous,
    };
  },
};
