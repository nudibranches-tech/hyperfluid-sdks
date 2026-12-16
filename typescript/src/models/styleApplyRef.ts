// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type ChangeRef, ChangeRefSerializer } from "./changeRef.js";
/** An Apply Change, by number, with the version it writes. */
export interface StyleApplyRef {
  change: ChangeRef;
  version: number;
}

/** Converts `StyleApplyRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleApplyRefSerializer = {
  parse(json: any, path = "$"): StyleApplyRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change", "version"]),
      change: ChangeRefSerializer.parse(json["change"], decodePath(path, "change")),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: StyleApplyRef): any {
    return {
      ...extraProperties(value, ["change", "version"]),
      change: ChangeRefSerializer.serialize(value.change),
      version: value.version,
    };
  },
};
