// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface ArgocdRevisionOverride {
  applied: string;
  at: Date;
  byName: string;
  original: string;
}

/** Converts `ArgocdRevisionOverride` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdRevisionOverrideSerializer = {
  parse(json: any, path = "$"): ArgocdRevisionOverride {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["applied", "at", "by_name", "original"]),
      applied: decodeString(json["applied"], path, "applied"),
      at: decodeDateTime(json["at"], path, "at"),
      byName: decodeString(json["by_name"], path, "by_name"),
      original: decodeString(json["original"], path, "original"),
    };
  },

  serialize(value: ArgocdRevisionOverride): any {
    return {
      ...extraProperties(value, ["applied", "at", "byName", "original"]),
      applied: value.applied,
      at: value.at,
      by_name: value.byName,
      original: value.original,
    };
  },
};
