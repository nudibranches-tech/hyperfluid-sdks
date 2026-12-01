// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * An account's source restriction, before and after a change. `null` is no
 * restriction, `[]` no source allowed.
 */
export interface SftpSourceCidrsChange {
  current?: string[] | null | undefined;
  previous?: string[] | null | undefined;
}

/** Converts `SftpSourceCidrsChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpSourceCidrsChangeSerializer = {
  parse(json: any, path = "$"): SftpSourceCidrsChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "previous"]),
      current:
        json["current"] != null
          ? decodeList(
              json["current"],
              path,
              "current",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["current"],
      previous:
        json["previous"] != null
          ? decodeList(
              json["previous"],
              path,
              "previous",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["previous"],
    };
  },

  serialize(value: SftpSourceCidrsChange): any {
    return {
      ...extraProperties(value, ["current", "previous"]),
      current: value.current,
      previous: value.previous,
    };
  },
};
