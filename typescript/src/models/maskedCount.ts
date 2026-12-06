// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject } from "../decode.js";
/**
 * What was masked before the text left the platform, per secret kind
 * (`SecretKind::as_str`).
 */
export interface MaskedCount {
  byKind: { [key: string]: number };
  total: number;
}

/** Converts `MaskedCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const MaskedCountSerializer = {
  parse(json: any, path = "$"): MaskedCount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["by_kind", "total"]),
      byKind: decodeMap(
        json["by_kind"],
        path,
        "by_kind",
        (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: MaskedCount): any {
    return {
      ...extraProperties(value, ["byKind", "total"]),
      by_kind: value.byKind,
      total: value.total,
    };
  },
};
