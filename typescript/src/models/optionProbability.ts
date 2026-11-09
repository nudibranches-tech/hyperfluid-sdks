// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface OptionProbability {
  label: string;
  probability: number;
}

/** Converts `OptionProbability` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptionProbabilitySerializer = {
  parse(json: any, path = "$"): OptionProbability {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["label", "probability"]),
      label: decodeString(json["label"], path, "label"),
      probability: decodeNumber(json["probability"], path, "probability"),
    };
  },

  serialize(value: OptionProbability): any {
    return {
      ...extraProperties(value, ["label", "probability"]),
      label: value.label,
      probability: value.probability,
    };
  },
};
