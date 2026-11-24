// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CanonicalRefs {
  attackClass: string;
  boundary: string;
  lifecycle?: string | null | undefined;
  subsystem: string;
  surface: string;
}

/** Converts `CanonicalRefs` values from (`parse`) and to (`serialize`) their JSON form. */
export const CanonicalRefsSerializer = {
  parse(json: any, path = "$"): CanonicalRefs {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attack_class",
        "boundary",
        "lifecycle",
        "subsystem",
        "surface",
      ]),
      attackClass: decodeString(json["attack_class"], path, "attack_class"),
      boundary: decodeString(json["boundary"], path, "boundary"),
      lifecycle:
        json["lifecycle"] != null
          ? decodeString(json["lifecycle"], path, "lifecycle")
          : json["lifecycle"],
      subsystem: decodeString(json["subsystem"], path, "subsystem"),
      surface: decodeString(json["surface"], path, "surface"),
    };
  },

  serialize(value: CanonicalRefs): any {
    return {
      ...extraProperties(value, [
        "attackClass",
        "boundary",
        "lifecycle",
        "subsystem",
        "surface",
      ]),
      attack_class: value.attackClass,
      boundary: value.boundary,
      lifecycle: value.lifecycle,
      subsystem: value.subsystem,
      surface: value.surface,
    };
  },
};
