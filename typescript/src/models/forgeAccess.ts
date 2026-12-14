// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The page of the forge the caller may now open. */
export interface ForgeAccess {
  url: string;
}

/** Converts `ForgeAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgeAccessSerializer = {
  parse(json: any, path = "$"): ForgeAccess {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["url"]),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: ForgeAccess): any {
    return {
      ...extraProperties(value, ["url"]),
      url: value.url,
    };
  },
};
