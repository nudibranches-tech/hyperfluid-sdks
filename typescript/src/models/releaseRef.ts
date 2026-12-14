// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A release named by its number, as a Change's "Live in Release N" links it. */
export interface ReleaseRef {
  id: string;
  number?: number | null | undefined;
  patch: number;
}

/** Converts `ReleaseRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseRefSerializer = {
  parse(json: any, path = "$"): ReleaseRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "number", "patch"]),
      id: decodeString(json["id"], path, "id"),
      number:
        json["number"] != null
          ? decodeInteger(json["number"], path, "number")
          : json["number"],
      patch: decodeInteger(json["patch"], path, "patch"),
    };
  },

  serialize(value: ReleaseRef): any {
    return {
      ...extraProperties(value, ["id", "number", "patch"]),
      id: value.id,
      number: value.number,
      patch: value.patch,
    };
  },
};
