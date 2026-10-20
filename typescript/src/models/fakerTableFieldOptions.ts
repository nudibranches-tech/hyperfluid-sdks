// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject } from "../decode.js";

export interface FakerTableFieldOptions {
  blank?: number | null | undefined;
}

/** Converts `FakerTableFieldOptions` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerTableFieldOptionsSerializer = {
  parse(json: any, path = "$"): FakerTableFieldOptions {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["blank"]),
      blank:
        json["blank"] != null
          ? decodeNumber(json["blank"], path, "blank")
          : json["blank"],
    };
  },

  serialize(value: FakerTableFieldOptions): any {
    return {
      ...extraProperties(value, ["blank"]),
      blank: value.blank,
    };
  },
};
