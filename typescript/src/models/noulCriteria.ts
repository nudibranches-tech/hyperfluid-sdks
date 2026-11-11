// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject } from "../decode.js";

export interface NoulCriteria {
  /** What counts as no. */
  false?: unknown | undefined;
  /** What counts as yes. */
  true?: unknown | undefined;
}

/** Converts `NoulCriteria` values from (`parse`) and to (`serialize`) their JSON form. */
export const NoulCriteriaSerializer = {
  parse(json: any, path = "$"): NoulCriteria {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["false", "true"]),
      false: json["false"],
      true: json["true"],
    };
  },

  serialize(value: NoulCriteria): any {
    return {
      ...extraProperties(value, ["false", "true"]),
      false: value.false,
      true: value.true,
    };
  },
};
