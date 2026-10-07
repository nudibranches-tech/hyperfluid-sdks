// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A sender pattern used to filter inbound email by the `From` address.
 * The pattern is matched case-insensitively as an exact address or domain suffix.
 */
export interface SenderPattern {
  pattern: string;
}

/** Converts `SenderPattern` values from (`parse`) and to (`serialize`) their JSON form. */
export const SenderPatternSerializer = {
  parse(json: any): SenderPattern {
    return {
      ...extraProperties(json, ["pattern"]),
      pattern: json["pattern"],
    };
  },

  serialize(value: SenderPattern): any {
    return {
      ...extraProperties(value, ["pattern"]),
      pattern: value.pattern,
    };
  },
};
