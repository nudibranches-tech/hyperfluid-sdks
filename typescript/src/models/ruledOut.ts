// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface RuledOut {
  /** At most 200 characters. */
  statement: string;
  step: number;
}

/** Converts `RuledOut` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuledOutSerializer = {
  parse(json: any, path = "$"): RuledOut {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["statement", "step"]),
      statement: decodeString(json["statement"], path, "statement"),
      step: decodeInteger(json["step"], path, "step"),
    };
  },

  serialize(value: RuledOut): any {
    return {
      ...extraProperties(value, ["statement", "step"]),
      statement: value.statement,
      step: value.step,
    };
  },
};
