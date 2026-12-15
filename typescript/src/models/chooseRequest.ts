// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** The choice the person picks on a question of the Builder's. */
export interface ChooseRequest {
  /** The choice, 0-based, as the question lists them. */
  choice: number;
}

/** Converts `ChooseRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChooseRequestSerializer = {
  parse(json: any, path = "$"): ChooseRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["choice"]),
      choice: decodeInteger(json["choice"], path, "choice"),
    };
  },

  serialize(value: ChooseRequest): any {
    return {
      ...extraProperties(value, ["choice"]),
      choice: value.choice,
    };
  },
};
